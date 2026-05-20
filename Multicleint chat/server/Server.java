import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;

public class Server {

    private static List<ClientHandler> clients = Collections.synchronizedList(new ArrayList<>());
    private static Connection conn;

    public static void main(String[] args) throws Exception {

        setupDatabase();

        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started...");

        while (true) {
            Socket socket = serverSocket.accept();
            ClientHandler client = new ClientHandler(socket);
            clients.add(client);
            new Thread(client).start();
        }
    }

    private static void setupDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection tempConn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/",
                    "root",
                    "");
                 Statement stmt = tempConn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS chatapp");
            }

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/chatapp",
                    "root",
                    "");

            try (Statement createTable = conn.createStatement()) {
                createTable.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS messages (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user VARCHAR(255), " +
                    "msg TEXT, " +
                    "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
                );
            }

            System.out.println("Connected to MySQL. Messages will be saved.");
        } catch (Exception e) {
            conn = null;
            System.out.println("MySQL is not available. Chat will run without saving messages.");
            System.out.println("Start XAMPP MySQL if you want message history in the database.");
        }
    }

    static class ClientHandler implements Runnable {

        private Socket socket;
        private DataInputStream dis;
        private DataOutputStream dos;
        private String name;

        public ClientHandler(Socket socket) throws Exception {
            this.socket = socket;

            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());

            name = dis.readUTF();
            broadcast(name + " joined the chat");
        }

        public void run() {
            try {
                while (true) {
                    String type = dis.readUTF();

                    if ("FILE".equals(type)) {
                        String filename = dis.readUTF();
                        long fileSize = dis.readLong();
                        receiveFile(filename, fileSize);
                    } else if ("MSG".equals(type)) {
                        String msg = dis.readUTF();
                        saveMessage(name, msg);
                        broadcast(name + ": " + msg);
                    }
                }

            } catch (Exception e) {
                System.out.println(name + " disconnected");
            } finally {
                clients.remove(this);
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
                broadcast(name + " left the chat");
            }
        }

        private void saveMessage(String user, String msg) {
            if (conn == null) {
                return;
            }

            try {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO messages(user, msg) VALUES (?, ?)");
                ps.setString(1, user);
                ps.setString(2, msg);
                ps.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void broadcast(String message) {
            synchronized (clients) {
                for (ClientHandler c : clients) {
                    try {
                        c.dos.writeUTF(message);
                        c.dos.flush();
                    } catch (IOException e) {
                        System.out.println("Failed to send message to " + c.name);
                    }
                }
            }
        }

        
        private void receiveFile(String filename, long fileSize) throws IOException {
            FileOutputStream fos = new FileOutputStream("server_" + filename);
            byte[] buffer = new byte[4096];
            long remaining = fileSize;

            while (remaining > 0) {
                int bytes = dis.read(buffer, 0, (int) Math.min(buffer.length, remaining));
                if (bytes == -1) {
                    throw new EOFException("Connection closed while receiving file");
                }
                fos.write(buffer, 0, bytes);
                remaining -= bytes;
            }

            fos.close();
            broadcast(name + " sent file: " + filename);
        }
    }
}

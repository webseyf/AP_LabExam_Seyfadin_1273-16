import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 1234);

        DataInputStream dis = new DataInputStream(
                socket.getInputStream());

        DataOutputStream dos = new DataOutputStream(
                socket.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        dos.writeUTF(name);
        dos.flush();

        // RECEIVE THREAD
        new Thread(() -> {
            try {
                String msg;
                while ((msg = dis.readUTF()) != null) {
                    System.out.println(msg);
                }
            } catch (Exception e) {}
        }).start();

        // SEND LOOP
        while (true) {
            String msg = sc.nextLine();

            // FILE SEND
            if (msg.startsWith("sendfile ")) {
                String path = msg.substring(9);
                File file = new File(path);

                if (!file.exists()) {
                    System.out.println("File not found!");
                    continue;
                }

                dos.writeUTF("FILE");
                dos.writeUTF(file.getName());
                dos.writeLong(file.length());

                FileInputStream fis = new FileInputStream(file);
                byte[] buffer = new byte[4096];
                int bytes;

                while ((bytes = fis.read(buffer)) > 0) {
                    dos.write(buffer, 0, bytes);
                }

                fis.close();
                dos.flush();
                System.out.println("File sent!");
                continue;
            }

            dos.writeUTF("MSG");
            dos.writeUTF(msg);
            dos.flush();
        }
    }
}

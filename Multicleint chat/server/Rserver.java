import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class MyRemoteServer{
    public static void main(String[] args){
        try{
           LocateRegistry.createRegistry(1099);
           System.out.println("RMI registry is running on 1099");

           //if i have MyRemoteImpl class
           MyRemoteImpl remoteobj = new MyRemoteImpl();
           System.out.println("the remote object crated on server here");

           Naming.rebind("rmi://localhost/myremoteman", remoteobj);
           System.out.println("Step 3: Object is registered as 'MyRemote'.");
           System.out.println("Server is officially ready and waiting for a client...");
        }
        catch(Exception e){
           System.err.println("server error excetpion", e.toString());
           e.printStackTrace();
        }
    }
}
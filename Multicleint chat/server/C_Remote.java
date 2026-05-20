import java.rmi.Naming;
import java.rmi.RemoteException;

public class MyRemoteClient{
    public static void main(String[] args){
        try{
          MyRemoteInterface remoteobj = (MyremoteInterface) Naming.lookup("rmi://localhost/myremoteman");
          System.out.println("connected to remote object by code above")

          remoteobj.doSomething();
          System.out.print("method excuted successfully on the server");

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }
}
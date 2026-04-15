//intrerface
import java.rmi.*;

public interface Fact extends Remote {
    int factorial(int n) throws RemoteException; // method
}

//server
import java.rmi.*;

public class Server {
    public static void main(String[] a) throws Exception {

        Naming.rebind("rmi://localhost/fact", new FactImpl()); // bind object
        System.out.println("Server ready");
    }
}

//client
import java.rmi.*;

public class Client {
    public static void main(String[] a) throws Exception {

        Fact f = (Fact) Naming.lookup("rmi://localhost/fact"); // lookup
        System.out.println("Factorial: "+f.factorial(5)); // call method
    }
}


//implementation
import java.rmi.*;
import java.rmi.server.*;

public class FactImpl extends UnicastRemoteObject implements Fact {

    FactImpl() throws RemoteException {}

    public int factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++) f*=i; // factorial logic
        return f;
    }
}
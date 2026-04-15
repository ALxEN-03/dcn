//server code
import java.net.*;

public class IPServer {
    public static void main(String[] a) throws Exception {

        ServerSocket ss = new ServerSocket(1234); // start server
        int count = 0;

        while(count < 3){ // N clients (3 here)
            Socket s = ss.accept(); // accept client
            System.out.println("Client IP: " + s.getInetAddress()); // display IP
            count++;
        }

        ss.close();
    }
}

//client code
import java.net.*;

public class Client {
    public static void main(String[] a) throws Exception {

        new Socket("localhost",1234); // connect to server

    }
}
//server code
import java.io.*;
import java.net.*;

public class MultiServer {
    public static void main(String[] a) throws Exception {

        ServerSocket ss = new ServerSocket(1234); // start server
        System.out.println("Server started");

        while(true){ // allow multiple clients
            Socket s = ss.accept(); // accept client
            new ClientHandler(s).start(); // handle using thread
        }
    }
}

// Thread to handle each client
class ClientHandler extends Thread {
    Socket s;

    ClientHandler(Socket s){
        this.s = s;
    }

    public void run(){
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String msg = in.readLine(); // receive message
            System.out.println("Client: "+msg); // print on server
            s.close();
        }catch(Exception e){}
    }
}

//client code 
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] a) throws Exception {

        Socket s = new Socket("localhost",1234); // connect
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        out.println("Hello from client"); // send message

        s.close();
    }
}
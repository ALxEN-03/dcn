//server code
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] a) throws Exception {

        ServerSocket ss = new ServerSocket(1234); // create server
        Socket s = ss.accept(); // wait for client

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String msg = in.readLine(); // receive message
        out.println(msg); // send back same message (echo)

        ss.close();
    }
}

//client code
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] a) throws Exception {

        Socket s = new Socket("localhost",1234); // connect to server

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        out.println("Hello"); // send message
        System.out.println(in.readLine()); // receive echo

        s.close();
    }
}
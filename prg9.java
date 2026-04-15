//server code
import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] a) throws Exception {

        ServerSocket ss = new ServerSocket(1234); // start server
        Socket s = ss.accept(); // wait for client

        InputStream in = s.getInputStream(); // receive data
        FileOutputStream fout = new FileOutputStream("output.txt"); // write to file

        int ch;
        while((ch = in.read()) != -1){
            fout.write(ch); // write byte
        }

        fout.close();
        s.close();
    }
}

//client code
import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] a) throws Exception {

        Socket s = new Socket("localhost",1234); // connect

        FileInputStream fin = new FileInputStream("input.txt"); // read file
        OutputStream out = s.getOutputStream(); // send data

        int ch;
        while((ch = fin.read()) != -1){
            out.write(ch); // send byte
        }

        fin.close();
        s.close();
    }
}
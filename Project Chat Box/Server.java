import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Server {
    public static void main(String[] args) {
    
    try{
           ServerSocket ss=new ServerSocket(1234);
           System.out.println("Server is listening on port 1234...");

           Socket clientSocket=ss.accept();
           System.out.println("Client connected: " + clientSocket.getInetAddress());

          InputStreamReader RawData= new InputStreamReader(clientSocket.getInputStream());
          BufferedReader in=new BufferedReader(RawData);
          String msg;
          while((msg=in.readLine())!=null){
            
            System.out.println("client msg :"+msg);
         }
    } catch (IOException e) {
            e.printStackTrace();
        }
     
    
    }
   
}

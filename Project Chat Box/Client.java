import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
   

    public static void main(String[] args) {
        try{
            String host="localhost";
            int port=1234;
            Socket socket=new Socket(host,port);
            System.out.println("connected to server.....");
            PrintWriter out=new PrintWriter(socket.getOutputStream(),true);

            Scanner sc=new Scanner(System.in);
            String msg;
            while(true){
                System.out.println("You: ");
                msg=sc.nextLine();

                out.println(msg);
                if(msg.equals("exit")){
                    break;
                }
            }
            socket.close();
            sc.close();
            System.out.println("disconnected");
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}



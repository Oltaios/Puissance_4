package swing.puissance4.Network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SocketClient {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public void startConnection(String ip, int port) throws IOException {
            try{
            clientSocket = new Socket(ip, port);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            }
            catch(Exception e){
                System.err.println("Erreur client socket");
            }
    }

    public String sendMessage(String msg) {         
        out.println(msg);
        String resp = null;
        try{
            resp = in.readLine();
        }
        catch(Exception e){
            System.err.println("ERROR");
        }
        return resp;
    }

    public void stopConnection() {
        try{
            in.close();
            out.close();
            clientSocket.close();
        }
        catch(Exception e){
            System.err.println("ERROR");
        }
    }
}

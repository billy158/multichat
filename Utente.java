
package socket.multiChat;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Utente implements Runnable{
    
    private Socket connessione = null;
    private InputStreamReader in;
    private BufferedReader sIN;
    private OutputStream out;
    private PrintWriter sOUT;
    private boolean c=true;
    private BufferedReader dalClient;
    private PrintStream alClient;
    private MultiServer server;
    private int numeroClient;
    
    Utente (Socket conn,MultiServer server, int numeroClient){
        this.numeroClient=numeroClient;
        this.server=server;
        try {
            connessione = conn;
            dalClient = new BufferedReader(new InputStreamReader(connessione.getInputStream()));
            alClient = new PrintStream(connessione.getOutputStream());
        
            alClient.println("Chat Pronta");
         } catch (IOException ex) {
            Logger.getLogger(Utente.class.getName()).log(Level.SEVERE, null, ex);
        }
	   


        new Thread(this).start();
    }

    public void run() {
        
        try{
            String frase = "";
            while(c){
                
                  frase = dalClient.readLine();
                  System.out.println("Ricezione dal client");
                  server.invia(frase,numeroClient);
            }
            connessione.close();
        }catch(IOException e){
            System.out.println(e);
        }
    }

    public void invia (String text){
        alClient.println(text);
    }

}

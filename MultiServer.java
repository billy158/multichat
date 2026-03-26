package socket.multiChat;

import java.net.*; 
import java.io.*; 
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
  
public class MultiServer {

private int numeroClient=1;
private ArrayList<Utente> utenti= new ArrayList<Utente>();
 
  public void start()   
  { 
    try 
    {
      ServerSocket serverSocket = new ServerSocket(5000); 
      while (true) { 
         System.out.println("Server in attesa ... "); 
         Socket socket = serverSocket.accept(); 
         System.out.println("3 Server socket  " + socket); 
         Utente nuovoUtente = new Utente(socket,this, numeroClient); 
         utenti.add(nuovoUtente);
         
         numeroClient++;
      } 
    }
    catch (Exception e) 
    {
        System.out.println(e.getMessage());
        System.out.println("Errore durante l'istanza del server !");
        System.exit(1);
    }
  } 

  public static void main (String[] args)   
  { 
     MultiServer tcpServer = new MultiServer(); 
     tcpServer.start(); 
   } 

    void invia(String stringaRicevuta, int numeroClient) {
            //si invia il messaggio di un utente a tutti gli altri
        System.out.println("Ricezione dal client: "+stringaRicevuta+" - "+numeroClient);
            try {
                for (int i=0;i<utenti.size();i++){
                    Utente u=utenti.get(i);
                    u.invia(numeroClient+" - " +stringaRicevuta);
                 
                }
            } catch (Exception ex) {
                Logger.getLogger(MultiServer.class.getName()).log(Level.SEVERE, null, ex);
           
        }
    }

   

  
}

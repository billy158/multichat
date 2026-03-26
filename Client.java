/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package socket.multiChat;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

/**
 *
 * @author depietro
 */
public class Client extends JFrame implements ActionListener{
    
    String nomeServer ="192.168.1.196";      //indirizzo ip server (macchina tafe)            // indirizzo server locale
    int portaServer   = 5000;                        // porta x servizio data e ora
    Socket miosocket;                                
    String stringaUtente;                            // stringa inserita da utente
    String stringaRicevutaDalServer;                 // stringa ricevuta dal server
    PrintStream outVersoServer;                 // stream di output
    BufferedReader inDalServer;                      // stream di input 
    private JTextField txt1;
    private JButton btn;
    private JTextArea textArea;
    
    private void inizializza(){
        
        setSize(600, 400);
        setTitle("Titolo della finestra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //impostazione del pannello contenitore
        JPanel panel=new JPanel();
        panel.setLayout(null);

        //aggiunta dei controlli
        JLabel lab1=new JLabel("Inserisci testo:");
        lab1.setBounds(5, 5, 100, 20);
        
        txt1=new JTextField();
        txt1.setBounds(105, 5, 150, 20);
        
        btn=new JButton("Invia messaggio");
        btn.setBounds(5, 30, 150, 30);
        btn.addActionListener(this);
       
        panel.add(lab1);
        panel.add(txt1);
        panel.add(btn);
        
        
        //gestione text area
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea); 
        textArea.setEditable(false);
        scrollPane.setBounds(300, 10, 200, 200);
        
        
        panel.add(scrollPane);
        
        setContentPane(panel);
       setVisible(true);

     }
    
     public void comunica() {
         while (true)
             
            try                       
            {
              //leggo la risposta dal server 
              stringaRicevutaDalServer=inDalServer.readLine();
              textArea.append(stringaRicevutaDalServer+"\n");

            } 
            catch (Exception e) 
            {
              System.out.println(e.getMessage());
              System.out.println("Errore durante la comunicazione col server!");
              System.exit(1);
            }
     }
     
     public Socket connetti(){
    System.out.println("CLIENT partito in esecuzione ...");
    try {    
     
        // Crea il socket  
        miosocket = new Socket(nomeServer,portaServer);
       // associo due oggetti al socket per effettuare la scrittura e la lettura 
        outVersoServer = new PrintStream(miosocket.getOutputStream());
        inDalServer    = new BufferedReader(new InputStreamReader (miosocket.getInputStream()));
    } catch (UnknownHostException e){
        System.err.println("Host sconosciuto"); } 
    catch (Exception e) 
   {
      System.out.println(e.getMessage());
      System.out.println("Errore durante la connessione!");
      System.exit(1);
   }
   return miosocket;
 }
     
     public static void main(String args[]) {
     Client cliente = new Client();
     cliente.inizializza();     
     cliente.connetti();
     cliente.comunica();
  }   

    public void actionPerformed(ActionEvent e) {
       
        try {
            if (e.getActionCommand().equals("Invia messaggio")){
                 
                    outVersoServer.println(txt1.getText());
                    txt1.setText("");
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
       
        
    }
    
    
    
}

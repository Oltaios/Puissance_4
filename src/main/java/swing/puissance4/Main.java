package swing.puissance4;

import javax.swing.JFrame;

import swing.puissance4.Game.Puissance4JFrame;

public class Main {
  public static void main(String[] args){
    /*try{
      SocketServer.startServer();
    }
    catch(Exception e){
      System.err.println("Erreur lors du démarrage du serveur");
    }

    try {
      Thread.sleep(3000); // Pause de 1 seconde (1000 millisecondes)
    } catch (InterruptedException e) {
      // Gérer l'interruption (ex: logger ou ignorer)
      Thread.currentThread().interrupt(); // Bonne pratique : rétablir le flag d'interruption
    }

    try{
      SocketClient socketClient = new SocketClient();
      //List<String> listAddress = NetworkHelper.getIpAddress();
      //for(String ipAddress : listAddress){
        //System.out.println("Ip serveur tentative : " + ipAddress);
        socketClient.startConnection("192.168.1.12", 6666);
        String response = socketClient.sendMessage("hello server");
        System.out.println("Réponse serveur = " + response);
      //}
    }
    catch(Exception e){
      System.err.println("Erreur lors du démarrage du client : " + e.toString() );
    }*/
    //GreetClient client = new GreetClient();
    //client.startConnection("192.168.1.12", 6666);
    //String response = client.sendMessage("hello server");
    //System.out.println("Réponse du serveur = " + response);
    JFrame fenetre = new Puissance4JFrame();

  }       
}

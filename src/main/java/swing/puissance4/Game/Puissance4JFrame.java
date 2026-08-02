package swing.puissance4.Game;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Puissance4JFrame extends JFrame {
  CerclePanel cerclePanel;

  public Puissance4JFrame(){

    this.setTitle("Puissance 4");
    //this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);       
    this.setExtendedState(this.getExtendedState() | JFrame.MAXIMIZED_BOTH);
    JPanel buttonPanel = new JPanel();
    buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
    buttonPanel.add(Box.createHorizontalGlue());
    JButton buttonRestart = new JButton("Restart");
    buttonRestart.addActionListener((ActionEvent e) -> {
      restartGame();
      System.out.println("I CLICKED ON RESTART"); 
    });
    buttonPanel.add(buttonRestart);
    buttonPanel.add(Box.createHorizontalGlue());
    this.setVisible(true);
    //JPanel cerclePanel = new CerclePanel(2560, 1440);
    cerclePanel = new CerclePanel(this.getWidth(), this.getHeight());

    this.getContentPane().setLayout(new BorderLayout());
    this.getContentPane().add(BorderLayout.CENTER,cerclePanel);
    this.getContentPane().add(BorderLayout.NORTH, buttonPanel);

    //Pour gérer le problème du premier affichage. Pour dessiner les cercles on doit avoir la taille de la Jframe, or elle vaut 0 avant l'appel 
    this.revalidate();
    this.repaint();

  }

  public void restartGame(){
    //cerclePanel = new CerclePanel(this.getWidth(), this.getHeight());
    //this.getContentPane().add(BorderLayout.CENTER,cerclePanel);
    cerclePanel.resetCercles();
    this.revalidate();
    this.repaint();
  }

}
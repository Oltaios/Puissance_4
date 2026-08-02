package swing.puissance4.Archive;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JPanel;
import javax.swing.Timer;

public class Panneau extends JPanel {
    private String texte = "Fuck les banquiers";
    private int xCoord = ThreadLocalRandom.current().nextInt(0, 1441);
    private int yCoord = ThreadLocalRandom.current().nextInt(0, 2561);
    private int rColor = 0;
    private int gColor = 0;
    private int bColor = 0;
    private int sizeString = 0;
    private List<Point> positions = new ArrayList<>(); // Liste pour stocker les positions
    Point nextPoint = new Point(xCoord, yCoord);;


    public Panneau() {
        this.nextPoint = new Point(xCoord, yCoord);
        // Crée un Timer qui appelle updatePosition toutes les 1000 ms (1 seconde)
        Timer timer = new Timer(1000, e -> {
            xCoord = ThreadLocalRandom.current().nextInt(0, 1441);
            yCoord = ThreadLocalRandom.current().nextInt(0, 2561);
            this.nextPoint = new Point(xCoord, yCoord);
            //positions.add(new Point(xCoord, yCoord));
            
            repaint(); // Demande à Swing de redessiner le composant
        });
        timer.start(); // Démarre le Timer
    }

    @Override
    public void paintComponent(Graphics g) {
        //super.paintComponent(g); // Appel obligatoire pour effacer l'ancien dessin
        //for (Point p : positions) {
            sizeString = ThreadLocalRandom.current().nextInt(10, 101);
            rColor = ThreadLocalRandom.current().nextInt(0,256);
            gColor = ThreadLocalRandom.current().nextInt(0,256);
            bColor = ThreadLocalRandom.current().nextInt(0,256);
            Font font = new Font("Courier", Font.BOLD, sizeString);
            g.setFont(font);
            g.setColor(new Color(rColor,gColor,bColor));
            g.drawString(texte, this.nextPoint.x, this.nextPoint.y); // Dessine le texte aux nouvelles coordonnées
        //}
    }
}

package swing.puissance4.Game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JPanel;

public class CerclePanel extends JPanel {
    private int xScreenSize;
    private int yScreenSize;
    private int xScreenSizePortion;
    private int xScreenSizePortionOffset;
    private int yScreenSizePortion;
    private int yScreenSizePortionOffSet ;
    private ArrayList<Cercle> listeCercles = new ArrayList<>();
    private int rayon = 50; // Rayon du cercle
    private boolean partieTerminee = false; //Booleen indiquant si on doit afficher le texte de fin de partie
    private GameLogic gameLogic;

    public CerclePanel(int xSize, int ySize) {
        this.gameLogic = new GameLogic();
        xScreenSize = xSize;
        yScreenSize = ySize;

        System.out.println("xScreenSize = " + xScreenSize);
        System.out.println("yScreenSize = " + yScreenSize);

        xScreenSizePortion = xScreenSize/7;
        xScreenSizePortionOffset = xScreenSizePortion / 4;
        yScreenSizePortion = yScreenSize/7;
        yScreenSizePortionOffSet = yScreenSizePortion + (yScreenSizePortion / 4);

        for(int i = 0; i < 7; i++){
            for(int j = 0; j < 6; j++){
                Point centre = new Point(xScreenSizePortionOffset + xScreenSizePortion*i, yScreenSizePortionOffSet + yScreenSizePortion*j);
                listeCercles.add(new Cercle(centre, 0, j, i));
                System.out.println("cercle colonne " + i + " ligne " + j + " ajouté");
            }
        }

        // Ajoute un écouteur de souris pour détecter les clics
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("J'ai cliqué !");
                Cercle cercleTrouve = estDansCercle(e.getPoint());
                // Vérifie si le clic est à l'intérieur du cercle
                if (cercleTrouve != null) {
                    partieTerminee = gameLogic.ajouterJeton(cercleTrouve.getNumLigne(), cercleTrouve.getNumColonne());
                    cercleTrouve.setCercleOwner(gameLogic.getPlayerTurn());
                    repaint(); // Redessine le cercle
                }
            }
        });
    }

    // Vérifie si un point est à l'intérieur du cercle
    private Cercle estDansCercle(Point p) {
        boolean estDansCercle = false;
        Iterator<Cercle> iterator = listeCercles.iterator();
        Cercle cercleTrouve = null;
        while(!estDansCercle && iterator.hasNext()){
            cercleTrouve = iterator.next();
            int dx = p.x - cercleTrouve.getCentre().x;
            int dy = p.y - cercleTrouve.getCentre().y;
            estDansCercle = (dx * dx + dy * dy) <= (rayon * rayon);
        }
        if(!estDansCercle){
            cercleTrouve = null;
        }
        if(cercleTrouve != null){
            System.out.println(cercleTrouve.toString());
        }

        return cercleTrouve;
    }

    @Override
    protected void paintComponent(Graphics g) {
        System.err.println("JE PAINT");
        super.paintComponent(g);
        if(partieTerminee){
            g.drawString("PARTIE TERMINEE", this.getWidth()/2, yScreenSizePortionOffSet - yScreenSizePortion);
        }
        // Dessine le cercle    
        for(Cercle cercle : listeCercles) {
            switch (cercle.getCercleOwner()) {
                case 1 -> g.setColor(Color.RED); // Couleur si cliqué par le joueur 1
                case 2 -> g.setColor(Color.BLUE); // Couleur si cliqué par le joueur 2
                default -> g.setColor(Color.GRAY); // Couleur par défaut
            }
            g.fillOval(cercle.getCentre().x - rayon, cercle.getCentre().y - rayon, rayon*2, rayon*2);
        }
    }

    @Override
    public Dimension getPreferredSize(){
        return new Dimension(800, 600);
    }

    public void resetCercles(){
        for(Cercle cercle : listeCercles){
            cercle.setCercleOwner(0);
        }

        this.gameLogic = new GameLogic();
        partieTerminee = false;
        System.out.println("RESET CERCLE CALLED");
    }
}
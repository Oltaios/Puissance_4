package swing.puissance4.Game;

import java.awt.Point;

public class Cercle {
    private Point centre;
    private int cercleOwner;
    private int numLigne;
    private int numColonne;

    public Cercle(Point centre, int cercleOwner, int numLigne, int numColonne){
        this.centre = centre;
        this.cercleOwner = cercleOwner;
        this.numLigne = numLigne;
        this.numColonne = numColonne;
    }

    @Override
    public String toString(){
        return "------Cercle------\n--Numéro ligne = " + numLigne + "--\n--Numéro colonne = " + numColonne + "--\n--Etat cercle = " + cercleOwner + "--";
    }

    public Point getCentre() {
        return centre;
    }

    public void setCentre(Point centre) {
        this.centre = centre;
    }

    public int getCercleOwner() {
        return cercleOwner;
    }

    public void setCercleOwner(int cercleOwner) {
        this.cercleOwner = cercleOwner;
    }

    public int getNumLigne() {
        return numLigne;
    }

    public void setNumLigne(int numLigne) {
        this.numLigne = numLigne;
    }

    public int getNumColonne() {
        return numColonne;
    }

    public void setNumColonne(int numColonne) {
        this.numColonne = numColonne;
    }

}

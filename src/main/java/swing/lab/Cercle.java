package swing.lab;

import java.awt.Point;

public class Cercle {
    private Point centre;
    private boolean estClique;
    private int numLigne;
    private int numColonne;

    public Cercle(Point centre, boolean estClique, int numLigne, int numColonne){
        this.centre = centre;
        this.estClique = estClique;
        this.numLigne = numLigne;
        this.numColonne = numColonne;
    }

    @Override
    public String toString(){
        return "------Cercle------\n--Numéro ligne = " + numLigne + "--\n--Numéro colonne = " + numColonne + "--\n--Cliqué = " + estClique + "--";
    }

    public Point getCentre() {
        return centre;
    }

    public void setCentre(Point centre) {
        this.centre = centre;
    }

    public boolean isEstClique() {
        return estClique;
    }

    public void setEstClique(boolean estClique) {
        this.estClique = estClique;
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

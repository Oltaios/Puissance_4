package swing.puissance4.Game;

import java.util.Arrays;

public class GameLogic {
    private int[][] memoireJetons;
    private int[][] directionsPossibles;
    private int playerTurn = 1;

    public GameLogic(){
        //7 colonnes
        //6 lignes
        // --> x+
        // |
        // |
        // V
        // y+
        this.memoireJetons = new int[][] {
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0}
        };
        
        this.directionsPossibles = new int[][] {
            {1,0},
            {1,1},
            {0,1},
            {-1,0},
            {-1,-1},
            {0,-1},
            {1,-1},
            {-1,1}
        };
        System.out.println("GameLogic initialized ! Memory state : " + Arrays.deepToString(this.memoireJetons));
    }

    //Retourne true si la partie est gagnée suite au dernier ajout de jeton
    public boolean ajouterJeton(int positionX, int positionY){
        System.out.println("ajouterJeton called for position x = " + positionX + " and position y = " + positionY);
        boolean isPartieGagnee = false;
        if(this.memoireJetons[positionX][positionY] == 0){
            this.memoireJetons[positionX][positionY] = this.playerTurn;
            isPartieGagnee = isPartieGagnee(positionX, positionY);
        }
        else{
            System.out.println("Erreur, jeton déjà présent à cette position");
        }
        this.changePlayerTurn();
        return isPartieGagnee;
    }

    private boolean isPartieGagnee(int positionXDernierJeton, int positionYDernierJeton){
        //System.out.println("isPartieGagnee called for position x = " + positionXDernierJeton + " and position y = " + positionYDernierJeton);
        boolean partieGagnee = false;
        for(int[] direction : this.directionsPossibles){
            System.out.println("------- Check direction x = " + direction[0] + " y = " + direction[1] + "-------");
            int score = 1;
            int multipleVecteur = 1;
            boolean victoirePotentielle = true;
            while(victoirePotentielle){
                int xPositionToCheck = multipleVecteur*direction[0] + positionXDernierJeton;
                int yPositionToCheck = multipleVecteur*direction[1] + positionYDernierJeton;
                System.out.println("While for direction x = " + xPositionToCheck + " y = " + yPositionToCheck);
                if(isPositionDansLaGrille(xPositionToCheck, yPositionToCheck) && this.memoireJetons[xPositionToCheck][yPositionToCheck] == this.playerTurn){
                    System.out.println("J'ai trouvé un jeton voisin en x = " + xPositionToCheck + " y = " + yPositionToCheck);
                    score++;
                    if(score == 4){
                        System.out.println("--- PARTIE GAGNEE ---");
                        return true;
                    }
                    multipleVecteur++;
                }
                else{
                    score = 1;
                    victoirePotentielle = false;
                }
            }
        }



        return partieGagnee;
    }

    private boolean isPositionDansLaGrille(int x, int y){
        //System.out.println("Contrôle dans la grille pour x = " + x + " y = " + y);
        return(x >= 0 && x <= 5 && y >= 0 && y <= 6);
    }

    private void changePlayerTurn(){
        if(this.playerTurn == 1){
            this.playerTurn = 2;
        }
        else{
            this.playerTurn = 1;
        }
    }

    public int getPlayerTurn(){
        return this.playerTurn;
    }

}

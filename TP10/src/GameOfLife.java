import java.awt.*;
// Le jeu de la vie (Conway)

public class GameOfLife{
    final static int GSIZE = 16; // taille de la grille

    public static void initializeGrid(boolean[][] grille) {
        // initialisation de la grille
        for (int i = 0; i < GSIZE; i++) {
            for (int j = 0; j < GSIZE; j++) {
                grille[i][j] = false;
            }
        }

        // Set alive some cells - "Glider" or "planeur"
        grille[3][1] = true;
        grille[4][2] = true;
        grille[2][3] = true;
        grille[3][3] = true;
        grille[4][3] = true;
    }

    public static void drawGrid(boolean[][] grille,PixelScreen screen) {
        // affiche la grille
        for (int i = 0; i < GSIZE; i++) {
            for (int j = 0; j < GSIZE; j++) {
                if (grille[i][j])
                    screen.updatePixel(i, j, Color.BLACK);
                else
                    screen.updatePixel(i, j, Color.WHITE);
            }
        }
    }

    public static boolean[][] updateGrid(boolean[][] grille) {
        // calcule l'état suivant de la grille
        boolean[][] update = new boolean[GSIZE][GSIZE];

        for(int i = 0; i < grille.length; i++){
            for(int j = 0; j < grille.length; j++){
                // Rule 1 : Une case morte possédant exactement trois voisines vivantes
                // parmi les 8 devient vivante (elle naît), sinon elle reste morte.
                if(grille[i][j] == false && countAliveNeighbors(grille, i, j) == 3) {
                    update[i][j] = true;
                }
                // Rule 2 : Une case vivante possédant deux ou trois voisines vivantes le
                //         reste, sinon elle meurt.
                else if (grille[i][j] == true && (countAliveNeighbors(grille, i, j) == 2 ||
                                                    countAliveNeighbors(grille, i, j) == 3)
                        ){
                    update[i][j] = true;
                } else {
                    update[i][j] = false;
                }

            }
        }

        return(update);
    }

    public static void main(String[] args) {
        boolean[][] grille = new boolean[GSIZE][GSIZE];
        initializeGrid(grille);
        PixelScreen viewer = new PixelScreen(GSIZE, GSIZE,16);
        // The answer for the following should be 3
        System.out.println(countAliveNeighbors(grille,2,2));
        //System.out.println(countAliveNeighbors(grille,31,2));
        while(true) {
            drawGrid(grille,viewer);
            viewer.refreshAfter(128);
            grille=updateGrid(grille);
        }
    }

    /**
     * We are going to count the alive neighbors of a given cell with the positionI and positionJ.
     * @param grid
     * @param positionI
     * @param positionJ
     * @return
     */
    public static int countAliveNeighbors(boolean[][] grid, int positionI, int positionJ){
        int numberOfAliveCells = 0;

        // Cell (i-1, j-1)
        if(positionI > 0 && positionJ > 0 && grid[positionI - 1][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i, j-1)
        if(positionJ > 0 && grid[positionI][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i+1, j-1)
        if( (positionI + 1) < grid.length && positionJ > 0 && grid[positionI + 1][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i-1, j)
        if( positionI > 0 && grid[positionI - 1][positionJ] == true)
            numberOfAliveCells++;

        // Cell (i+1, j)
        if( (positionI + 1) < grid.length && grid[positionI + 1][positionJ] == true)
            numberOfAliveCells++;

        // Cell (i-1, j+1)
        if( positionI > 0 && (positionJ + 1) < grid.length && grid[positionI - 1][positionJ + 1] == true)
            numberOfAliveCells++;

        // Cell (i, j+1)
        if( (positionJ + 1) < grid.length && grid[positionI][positionJ + 1] == true)
            numberOfAliveCells++;

        // Cell (i+1, j+1)
        if( (positionI + 1) < grid.length && (positionJ + 1) < grid.length && grid[positionI + 1][positionJ + 1] == true)
            numberOfAliveCells++;

        return numberOfAliveCells;
    }

    /**
     * Il faut maintenant calculer l'état suivant d'une grille. Écrire la
     * fonction countAliveNeighbors qui calcule le nombre de voisins vivants
     * d'une case donnée. Cette fonction a besoin de 3 paramètres. Ne partez
     * pas dans un code compliqué, il faut juste considérer chacun des 8 voisins
     * l’un après l’autre et ajouter 1 au total ou non. Attention quand vous
     * accédez à la case immédiatement à gauche si vous êtes sur le bord de la
     * grille (i=0). Le mieux est de ne comptabiliser le voisin de gauche que si i>0. Même chose
     * pour les autres bords de la grille.
     *
     */
}

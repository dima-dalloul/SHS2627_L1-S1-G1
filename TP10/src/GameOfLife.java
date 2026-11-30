import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.Buffer;
// Le jeu de la vie (Conway)

public class GameOfLife {
    final static int GSIZE = 32; // taille de la grille

    public static void initializeGridClassicVersion(boolean[][] grille) {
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

    public static void drawGrid(boolean[][] grille, PixelScreen screen) {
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

    /**
     * Classic version of the game of life
     *
     * @param grille
     * @return
     */
    public static boolean[][] updateGrid(boolean[][] grille) {
        // calcule l'état suivant de la grille
        boolean[][] update = new boolean[GSIZE][GSIZE];

        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille.length; j++) {
                // Rule 1 : Une case morte possédant exactement trois voisines vivantes
                // parmi les 8 devient vivante (elle naît), sinon elle reste morte.
                if (grille[i][j] == false && countAliveNeighbors(grille, i, j) == 3) {
                    update[i][j] = true;
                }
                // Rule 2 : Une case vivante possédant deux ou trois voisines vivantes le
                //         reste, sinon elle meurt.
                else if (grille[i][j] == true && (countAliveNeighbors(grille, i, j) == 2 ||
                        countAliveNeighbors(grille, i, j) == 3)
                ) {
                    update[i][j] = true;
                } else {
                    update[i][j] = false;
                }

            }
        }

        return (update);
    }

    public static void main(String[] args) throws IOException{
        boolean[][] grille = new boolean[GSIZE][GSIZE];

        // Uncomment the following line for the classic version
        //initializeGridClassicVersion(grille);

        // UnComment the following line for the high life version
        //initializeGridHighLifeVersion(grille);

        // Uncomment the following line for the classic version with file import
        initializeGridClassicVersionFileImport(grille);

        PixelScreen viewer = new PixelScreen(GSIZE, GSIZE, 16);
        // The answer for the following should be 3
        System.out.println(countAliveNeighbors(grille, 2, 2));
        //System.out.println(countAliveNeighbors(grille,31,2));
        while (true) {
            drawGrid(grille, viewer);
            viewer.refreshAfter(128);

            // Uncomment the following line for the classic version
            grille = updateGrid(grille);

            // UnComment the following line for the high life version
            //grille=updateGridHighlifeVersion(grille);
        }
    }

    /**
     * We are going to count the alive neighbors of a given cell with the positionI and positionJ.
     *
     * @param grid
     * @param positionI
     * @param positionJ
     * @return
     */
    public static int countAliveNeighbors(boolean[][] grid, int positionI, int positionJ) {
        int numberOfAliveCells = 0;

        // Cell (i-1, j-1)
        if (positionI > 0 && positionJ > 0 && grid[positionI - 1][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i, j-1)
        if (positionJ > 0 && grid[positionI][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i+1, j-1)
        if ((positionI + 1) < grid.length && positionJ > 0 && grid[positionI + 1][positionJ - 1] == true)
            numberOfAliveCells++;

        // Cell (i-1, j)
        if (positionI > 0 && grid[positionI - 1][positionJ] == true)
            numberOfAliveCells++;

        // Cell (i+1, j)
        if ((positionI + 1) < grid.length && grid[positionI + 1][positionJ] == true)
            numberOfAliveCells++;

        // Cell (i-1, j+1)
        if (positionI > 0 && (positionJ + 1) < grid.length && grid[positionI - 1][positionJ + 1] == true)
            numberOfAliveCells++;

        // Cell (i, j+1)
        if ((positionJ + 1) < grid.length && grid[positionI][positionJ + 1] == true)
            numberOfAliveCells++;

        // Cell (i+1, j+1)
        if ((positionI + 1) < grid.length && (positionJ + 1) < grid.length && grid[positionI + 1][positionJ + 1] == true)
            numberOfAliveCells++;

        return numberOfAliveCells;
    }


    /**
     * Initialize grid for the highlife version
     *
     * @param grille
     */
    public static void initializeGridHighLifeVersion(boolean[][] grille) {
        // initialisation de la grille
        for (int i = 0; i < GSIZE; i++) {
            for (int j = 0; j < GSIZE; j++) {
                grille[i][j] = false;
            }
        }

        // Set alive some cells - "Glider" or "planeur" of highlife
        grille[3][2] = true;
        grille[4][2] = true;
        grille[5][2] = true;
        grille[2][3] = true;
        grille[2][4] = true;
        grille[2][5] = true;
    }

    /**
     * High life version of the game of life
     *
     * @param grille
     * @return
     */
    public static boolean[][] updateGridHighlifeVersion(boolean[][] grille) {
        // calcule l'état suivant de la grille
        boolean[][] update = new boolean[GSIZE][GSIZE];

        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille.length; j++) {
                // Rule 1 : une cellule morte y naît à l'étape suivante si elle est entourée de 3 ou 6 voisines vivantes
                if (grille[i][j] == false && (
                        countAliveNeighbors(grille, i, j) == 3 ||
                                countAliveNeighbors(grille, i, j) == 6
                )) {
                    update[i][j] = true;
                }

                // Rule 2 : une cellule vivante survit à l'étape suivante si elle est entourée de deux ou trois cellules
                // vivantes
                else if (grille[i][j] == true && (
                        countAliveNeighbors(grille, i, j) == 2 ||
                                countAliveNeighbors(grille, i, j) == 3)
                ) {
                    update[i][j] = true;
                } else {
                    update[i][j] = false;
                }
            }
        }

        return (update);
    }

    /**
     * Initialize grid for the classic version  by importing the intial grid
     *
     * @param grille
     */
    public static void initializeGridClassicVersionFileImport(boolean[][] grille) throws IOException {
        FileReader fr = new FileReader("initialGlider.txt");
        BufferedReader br = new BufferedReader(fr);

        String line = br.readLine();
        int lengthOfLine = line.length();

        for (int i = 0; i < GSIZE; i++) {
            for (int j = 0; j < GSIZE; j++) {
                if (line != null && j < lengthOfLine && line.charAt(j) == 'O')
                    grille[i][j] = true;
                else
                    grille[i][j] = false;
            }

            // We read the next line. If it's empty then we have reached the end of the file.
            line = br.readLine();
            if(line != null)
                lengthOfLine = line.length();
        }

        // Close of the reading streams
        br.close();
        fr.close();
    }
}

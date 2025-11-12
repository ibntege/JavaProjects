
import java.util.Random;
import java.util.Scanner;

/** This class represents a basic Life Matrix simulation,
 * where each cell in a grid is either true or false.
 * @author Ibrahimntege 
 * @date 09-04-2024
 * @course CSCI162
 * @instructor Dr. Xie
 *
 */

public class Life {

	/**
	 * The main method initializes the grid based on the user input and prints it.
	 *
	 * @param args Command line arguments (not used).
	 */
	public static void main(String[] args) {
		//Scanner object to read user input
		Scanner scanner = new Scanner(System.in);

		//Read the number of rows and columns for the grid from the user
		int rows = scanner.nextInt();
		int cols = scanner.nextInt();
		long seed = scanner.nextLong();

		//2D boolean array
		boolean [][] matrix = new boolean[rows][cols];

		generate(matrix,seed);
		print(matrix);


	}

	/** Generates a matrix in which each value (other than on the edge) is equally likely to be true or false.
	 * @param matrix The 2D boolean array representing the grid.
	 * @param seed The seed for the random number generator.
	 */
	public static void generate(boolean[][] matrix, long seed ) {

		Random rand = new Random(seed);

		// Loops through the cell, starting from index 1 to length-1 to avoid edges
		for( int i = 1; i < matrix.length - 1; i++) {
			for ( int j = 1; j < matrix[0].length - 1; j++) {

				matrix[i][j] = rand.nextBoolean();
			}
		}
	}

	/** Prints the grid to the console, using '#' to represent live cells
     * and '-' to represent dead cells.
	 * 
	 * @param print The 2D boolean array representing the grid to be printed.
	 */
	public static void print(boolean[][] print) {

		for(int i = 0; i < print.length; i++) {
			for(int j = 0; j < print[i].length; j++) {

				//Print '#' if the cell is true, otherwise print '-'
				if( print[i][j]) {

					System.out.print("# ");

				}else{

					System.out.print("- ");
				}


			}
			System.out.println();
		}
	}
}

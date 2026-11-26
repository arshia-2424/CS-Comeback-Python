/**
 * Displays a grid of numbers
 */
public class NumberGrid {

    /**
     * Displays a square grid of numbers using nested loops.
     * Growth function: n * n numbers printed
     * Time complexity: O(n^2) - Quadratic.
     * 
     * @param range number of row and columns
     */
    public void output(int range) {
        for (int row = 1; row <= range; row++) {
            for (int col = 1; col <= range; col++) {
                System.out.print(row + " ");
            }
            System.out.println();
        }
    }
}
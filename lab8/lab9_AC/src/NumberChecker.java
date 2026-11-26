/**
 * A class for Checking numbers in an array.
 */
public class NumberChecker {
/**
 * Find the largest number in an array of integers.
 * Growth function: n - 1 comparisons.
 * Time complexity: 0(n) - Linear.
 * 
 * @param numbers the array of numbers 
 * @return the largest number
 */

    public int findMax(Integer[] numbers) {
        int max = numbers[0];

        // Compare the remaining numbers with max 
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }
}
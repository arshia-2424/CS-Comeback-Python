public class Driver {
    public static void main(String[] args) {
        NumberChecker numChecker = new NumberChecker();
        int max = numChecker.findMax(
            new Integer[] {5, 2, 7, 9, 10, 1, 2}        
        );
    NumberGrid numGrid = new NumberGrid();
        numGrid.output(5);
        
        System.out.println("The maximum value is: " + max);
    }
}
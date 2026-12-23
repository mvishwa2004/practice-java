class sample2{
  public static void main(String args[]){
   int n = 5; // number of rows
        int[][] arr = new int[n + 1][n + 1]; // 1-indexed 2D array

        fillArray(arr, n);
        printPattern(arr, n);
    }

    // STEP 1: Fill the array column by column
    static void fillArray(int[][] arr, int n) {
        int counter = 1;
        for (int col = 0; col < n; col++) {
            for (int row = col + 1; row <= n; row++) {
                arr[row][col] = counter;
                counter++;
            }
        }
    }

    // STEP 2: Print row by row with correct spacing and column order
    static void printPattern(int[][] arr, int n) {
        for (int row = 1; row <= n; row++) {
            int gap = n - row;
            for (int s = 0; s < gap; s++) {
                System.out.print("    "); // indentation block
            }
            for (int col = row - 1; col >= 0; col--) {
                System.out.printf("%-4d", arr[row][col]); // left-align, width 4
            }
            System.out.println();
        }
  }
}
         
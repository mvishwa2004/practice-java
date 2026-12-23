public class TwoDArrayExample {
public static void main(String[] args) {
int[][] matrix = {
{1, 2, 3},
{4, 5, 6},
{7, 8, 9}
};
// Printing all elements using nested loops
for (int i = 0; i < matrix.length; i++) { // Iterating through rows
for (int j = 0; j < matrix[i].length; j++) { // Iterating through columns
System.out.print(matrix[i][j] + " ");
}
System.out.println(); // New line for each row
}
}
}

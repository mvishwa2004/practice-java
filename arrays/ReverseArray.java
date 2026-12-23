import java.util.Arrays;
public class ReverseArray {
public static void main(String[] args) {
int[] numbers = {10, 20, 30, 40, 50}; // Original array
// Reverse the array using a two-pointer technique
for (int i = 0, j = numbers.length - 1; i < j;  j--) {
int temp = numbers[i];
numbers[i] = numbers[j];
numbers[j] = temp;
}
System.out.println("Reversed Array: " + Arrays.toString(numbers));
}
}

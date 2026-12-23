import java.util.Arrays;
public class BinarySearch {
public static void main(String[] args) {
int[] numbers = {10, 20, 30, 40, 50}; // Sorted array
int key = 30; // Element to search
// Using built-in binarySearch() method from Arrays class
int index = Arrays.binarySearch(numbers, key);
if (index >= 0) {
System.out.println("Element found at index: " + index);
} else {
System.out.println("Element not found");
}
}
}

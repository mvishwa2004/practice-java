 class LinearSearch {
// Method to search for an element in an array
public static int search(int[] arr, int key) {
for (int i = 0; i < arr.length; i++) {
if (arr[i] == key) {
return i; // Return the index where the element is found
}
}
return -1; // Return -1 if the element is not found
}
public static void main(String[] args) {
int[] numbers = {10, 20, 30, 40, 50}; // Sample array
int key = 30; // Element to search
int index = search(numbers, key);
if (index != -1) {
System.out.println("Element found at index: " + index);
} else {
System.out.println("Element not found");
}
}
}

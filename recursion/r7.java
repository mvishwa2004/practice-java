// Print odd numbers up to N
public class r7 {
     public static void printEven(int n) {
        if (n == 0) {
            return; // base case
        }

        printEven(n - 1); // recursive call

        if (n % 2 != 0) {
            System.out.println(n);
        }
    }

    public static void main(String[] args) {
        int n = 10;
        printEven(n);
    }
}

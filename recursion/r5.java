// Find power of a number (xⁿ)
public class r5 {

    public static int power(int x, int n) {
        if (n == 0) {
            return 1; // base case
        }
        return x * power(x, n - 1); // formula
    }

    public static void main(String[] args) {
        int x = 2;
        int n = 5;

        System.out.println("Power is: " + power(x, n));
    }
}

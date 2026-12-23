import java.util.Scanner;

public class demo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();   // number of queries

        for (int query = 0; query < q; query++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int value = a;  // starting value

            for (int i = 0; i < n; i++) {
                value += (int)(Math.pow(2, i) * b);
                System.out.print(value + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

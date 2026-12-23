public class armgstrongnumber {
      public static void main(String args[]) {
        int num = 1000; // limit

        System.out.println("Armstrong numbers between 1 and " + num + ":");

        for (int i = 1; i <= num; i++) {
            int n = i;
            int original = n;
            int arm = 0;

            
            while (n != 0) {
                int rem = n % 10;
                arm = arm + (rem * rem * rem); // cube for 3-digit case
                n = n / 10;
            }

            if (arm == original) {
                System.out.println(original);
            }
        }
    }
}

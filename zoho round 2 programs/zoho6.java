class zoho6{
    public static void main(String[] args) {

        int a = 6, b = 4;

        // Addition
        int add = a + b;

        // Subtraction using +
        int sub = a + (-b);

        // Multiplication using +
        int mul = 0;
        for (int i = 0; i < b; i++)
            mul += a;

        // Division using +
        int div = 0, temp = b;
        while (temp <= a) {
            temp += b;
            div++;
        }

        System.out.println("Addition = " + add);
        System.out.println("Subtraction = " + sub);
        System.out.println("Multiplication = " + mul);
        System.out.println("Division = " + div);
    }
}
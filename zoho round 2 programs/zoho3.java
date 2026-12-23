class zoho3{
    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};

        int num1 = 0, num2 = 0;

        // Convert first array to number
        for (int i = 0; i < a.length; i++) {
            num1 = num1 * 10 + a[i];
        }

        // Convert second array to number
        for (int i = 0; i < b.length; i++) {
            num2 = num2 * 10 + b[i];
        }

        int sum = num1 + num2;

        System.out.println("Sum of all arrays: " + sum);
    }
}

/*
class zoho3{
public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};

        String s1 = "";
        String s2 = "";

        // Convert first array to string number
        for (int i = 0; i < a.length; i++) {
            s1 = s1 + a[i];
        }

        // Convert second array to string number
        for (int i = 0; i < b.length; i++) {
            s2 = s2 + b[i];
        }

        int sum = Integer.parseInt(s1) + Integer.parseInt(s2);

        System.out.println("Sum of all arrays: " + sum);
    }}
*/
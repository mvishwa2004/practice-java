class sample{
    public static void main(String[] args) {

        check("Qw!1");        // Weak
        check("Qwertyuiop");  // Medium
        check("QwertY123");   // Good
        check("Qwerty@123");  // Strong
    }

    static void check(String s) {

        boolean upper = false, digit = false, special = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z')
                upper = true;
            else if (ch >= '0' && ch <= '9')
                digit = true;
            else if (!(ch >= 'a' && ch <= 'z'))
                special = true;
        }

        // Rule 1: Length check (mandatory)
        if (s.length() < 8) {
            System.out.println("Weak");
        
        }

        int count = 1; // length rule satisfied

        if (upper) count++;
        if (digit) count++;
        if (special) count++;

        if (count == 2)
            System.out.println("Medium");
        else if (count == 3)
            System.out.println("Good");
        else if (count == 4)
            System.out.println("Strong");
            else
            System.out.println("Weak");
        
    }
}
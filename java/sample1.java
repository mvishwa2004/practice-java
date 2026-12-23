class Sample1 {
    public static void main(String args[]) {
        int num = -321;  // you can change this number
        int reversed = 0;
        int original = num;

        while (num != 0) {
            int digit = num % 10;      // get the last digit
            reversed = reversed * 10 + digit;  // build reversed number
            num = num / 10;            // remove last digit
        }

        System.out.println("Original number: " + original);
        System.out.println("Reversed number: " + reversed);

        if (original == reversed) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}

        
       
      
      
      
    




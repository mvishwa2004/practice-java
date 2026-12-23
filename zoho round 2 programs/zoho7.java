class zoho7{
    public static void main(String[] args) {

        String input = "He did a good deed";
        String[] words = input.split(" ");

        for (int i = 0; i < words.length; i++) {
            if (!isPalindrome(words[i])) {
                System.out.print(words[i] + " ");
            }
        }
    }

    static boolean isPalindrome(String word) {
        int start = 0;
        int end = word.length() - 1;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

}
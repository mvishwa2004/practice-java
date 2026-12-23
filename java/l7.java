class l7{
    public int reverse(int x) {
        int reverse=0;

        while (x != 0) {
            int digit = x % 10;
            reverse=reverse*10+digit;
            x /= 10;
        }

        return reverse;
    }

    public static void main(String[] args) {
        l7 solution=new l7();
        int x=123;
        int reverse=solution.reverse(x);
        System.out.println("Reversed:" + reverse);
    }
}

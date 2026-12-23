class expresion{
    public static void main(String args[]){
        int a=10;
        int b=0;
        try{
            System.out.println(a/b);
        }
        catch(ArithmeticException obj){
            System.out.println("b is o");
        }
        System.out.println("hello world");
    }
}
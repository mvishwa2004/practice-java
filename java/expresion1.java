public class expresion1 {
    static void check(int age){
        if(age<18){
            throw new ArithmeticException("age invalid");
        }
    }
    public static void main(String aa[]){
        try{
            check(12);
        }
        catch(Exception obj){
            System.out.println(obj.getMessage());
        }
        System.out.println("hello");
    }
}

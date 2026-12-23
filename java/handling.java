import java.util.InputMismatchException;
import java.util.Scanner;
class handling{
    public static void main(String args[]){

    
    Scanner obj=new Scanner(System.in);
    try{
    int a=obj.nextInt();
    int b=10/0;
        
    }
    catch(InputMismatchException e){
        System.out.println(e);
    }
    catch(ArithmeticException e){
        System.out.println("arithmetic exception"+e);
    }
    finally{
            System.out.println("hello ");
        }
    System.out.println("program finised");
    
}
}
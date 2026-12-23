import java.util.Scanner;

public class calculate {
      public static void main(String args[]){
    Scanner obj=new Scanner(System.in);
    System.out.println("enter the first:");
    double n1=obj.nextDouble();
    System.out.println("+,-,*,/=");
    char op=obj.next().charAt(0);
    System.out.println("enter the second number:");
    double n2=obj.nextDouble();
    double result;
    switch (op){
      case '+':
       result=n1+n2;
      System.out.println(result);
      break;
      case '-':
       result=n1-n2;
      System.out.println(result);
      break;
      case '*':
       result=n1*n2;
      System.out.println(result);
      break;
      case '/':
      
      if(n1!=0){
         result=n1/n2;
        System.out.println(result);
      }
      else{
        
        return;
      }
      break;
    
    default:
        System.out.println("invalid syntax");
        return;
      
      
    }
      
  }
}

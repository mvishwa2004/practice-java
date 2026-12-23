import java.util.Scanner;

public class swicth{
     public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
      int button=scan.nextInt();
      switch(button){
        case 1:System.out.println("hello");
        break;
        case 2:System.out.println("vanakam");
        break;
        case 3:System.out.println("good morning");
        break;
        default:System.out.println("good evening");
      }
      
    
}   
}

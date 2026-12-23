import java.util.Scanner;

public class condition {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int a=obj.nextInt();
        int b=obj.nextInt();
        if(a>b){
            System.out.println("a is greaterthan");

        }
        

        
            else if(a<b){
                System.out.println("a is small ");
            }
            
        
        else{
            System.out.println("a is equal");
        }
    }
    
}

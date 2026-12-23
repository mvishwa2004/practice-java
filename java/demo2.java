import java.util.Scanner;
public class demo2 {
    public static void main(String a[]){
        Scanner obj=new Scanner(System.in);
        int N=obj.nextInt();
        obj.close();
        for(int i=1;i<=10;i++){
            System.out.println(N+"x"+i+"="+(N*i));
        }
    }
}

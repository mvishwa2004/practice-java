import java.util.Scanner;
public class YesorNo {
      public static void main(String args[]) {
        Scanner obj = new Scanner(System.in);
        int t = obj.nextInt();
        obj.nextLine();
        for (int i = 1; i <= t; i++) {
            String s = obj.nextLine(); 
             s=s.toUpperCase();
            if (s.equals("YES")) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
       
    }
}

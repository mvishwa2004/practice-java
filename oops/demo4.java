public class demo4 {
    int x = 10;
  
    public static void main(String[] args) {
      demo4 a=new demo4();
      demo4 b=new demo4();
      b.x = 25; 
      System.out.println(a.x);
      System.out.println(b.x);
    }
  }
public class fibonnaci_series {
    public static void main (String args[]){
        
        int a=0;
        int b=1;
        System.out.println("fibonies series");
        for(int i=1;i<=10;i++){
            System.out.println(a);
              int c=a+b;
        a=b;
        b=c;
        }
      
    }
}

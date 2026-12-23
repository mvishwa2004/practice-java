/*
class recursion2{
 public static void main(String args[]){
  int n=5;
  int sum=0;
  
  for(int i=5;i>=1;i--){
    System.out.println(i);
  
    sum+=i;

  }
  
  System.out.println(sum);
 }
}
  */
public class recursion2 {
    public static void num(int i,int n,int sum){
        if(i==n){
            sum+=i;
            
            System.out.println(sum);
            System.out.println(i);
        }
        else{
            sum+=i;
           num(n,i+1,sum);
           
           System.out.println(i);
        }
       }
       public static void main(String args[]){
       num(1,5,0);
       }
}

public class prime {
      public static void main(String args[]){
   int n=21;
   boolean a=false;
   if(n==1||n==0){
    a=true;
   }
   for(int i=2;i<=n/2;i++){
    if(n%2==0){
        a=true;
        break;
    }
    
   }
   if(!a){
    System.out.println("it is a prime");
   }
   else{
    System.out.println("it is not a prime");
   }
    }
    
}

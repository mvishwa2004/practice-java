/*
class recursion{
 public static void main(String args[]){
  int n=5;
  int sum=0;
  
  for(int i=5;i>=1;i--){
    System.out.println(i);
    }
    }
}*/
class recursion{
    public  static void num(int n){
        if(n==0){
            return;
        }
        else{
            System.out.println(n);
           num(n-1);
        }
       }
       public static void main(String args[]){
        int n=5;
        num(5);
       }
}
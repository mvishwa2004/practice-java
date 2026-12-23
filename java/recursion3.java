public class recursion3 {
    public static int nums(int x,int n){
       
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        int a=nums(x,n-1);
        int b=x*a;
        return b;

    }
    public static void main(String args[]){
        int x=2;
        int n=5;
        int ans=nums(x,n);
        System.out.println(ans);
    }
}

class demo3{
    public static void main(String args[]){
        int a=0,b=1,n=10,i=1;
        
        while(i<=n){
            System.out.println(a);
            int c=a+b;
            int temp=a;
            a=b;
            b=c;
            
            i++;
        }
        
    }
}
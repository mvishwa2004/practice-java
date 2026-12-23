class calculate{
    int add(int n1,int n2){
        int r=n1+n2;
        return r;
    }
    
}
public class demo5 {
    public static void main(String a[]){
        calculate obj=new calculate();
        int result=obj.add(5,5);
        System.out.println(result);
    }
}

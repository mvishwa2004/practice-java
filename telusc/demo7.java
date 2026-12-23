class calculate{
    int add(int n1,int n2){
        return n1+n2;
    }
    int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }
}
public class demo7 {
    public static void main(String a[]){
        calculate obj=new calculate();
        int result=obj.add(3,3);
        int result1=obj.add(1,2,3);
        System.out.println(result);
        System.out.println(result1);
    }
}

public class sample7 {
    int num1;
    int num2;
    void getnum(int num1,int num2){
        this.num1=num1;
        this.num2=num2;
        
    }
    void number(){
        System.out.println(num1);
        System.out.println(num2);
    }
    public static void main(String args[]){
        sample7 obj=new sample7();
        obj.getnum(10,10);
        obj.number();
    }
}

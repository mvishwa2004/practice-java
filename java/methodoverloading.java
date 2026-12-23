// method overloading is same method name but changing the number of parameters
//method overloading multiple method can have the same with different parametrs
public class methodoverloading {
        public static void main(String[] args) {
        System.out.println("Hello, World!");
        hello obj=new hello();
        obj.main1();
        obj.main1(10); 
    }
}
class hello{
    void main1(){
        System.out.println("i am going");
    }
    void main1(int a){
        System.out.println(a);
    }
}

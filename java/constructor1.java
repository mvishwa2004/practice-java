// java is a special method used to initialize objects of a class
//if the same as the class and invoked automatically when an object is created using the new keyword
//constructor do not have a return type
public class constructor1 {
    int marks;
    String name;
    constructor1(){
        System.out.println("hello");
    }
    public static void main(String args[]){
        constructor1 obj1=new constructor1();
        constructor1 obj2=new constructor1();
        System.out.println(obj1.marks);
        System.out.println(obj2.name);
    }
    
}

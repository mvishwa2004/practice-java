//SINGLE LEVEL INHERITANCE
//one super class and one deriverd class
class animal{
    void eat(){
        System.out.println("animal can eat");
    }

}
class dog extends animal{
    void bark(){
        System.out.println("barks");
    }
}
class inheritance1{
    public static void main(String args[]){
        dog obj=new dog();
        obj.eat();
    }
}
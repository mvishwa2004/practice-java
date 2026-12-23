//Hierarchical Inheritance
//one super class and two subclass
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
class puppy extends animal{
    void weep(){
        System.out.println("puppy weep");
    }
}
class inheritance3{
    public static void main(String args[]){
        puppy obj=new puppy();
        obj.eat();
    }
}
//METHOD OVERRIDING
//same method name but child class are print
class dod{
    void adminstion(){
        System.out.println("doctor");
    }
}
class son{
    void adminstion(){
        System.out.println("engineering");
    }
}
class methodoveriding{
    public static void main(String args[]){
        son obj=new son();
        obj.adminstion();
    }
}
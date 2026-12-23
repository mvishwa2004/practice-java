/*the methodoverriding is same method is defined in both the superclass and the subclass 
then the method of the subclass overrides the method of the superclass this i known as method overridind*/
class hello{
    void main1(){
        System.out.println("hello java");
    }
    void main2(){
        System.out.println("hello python");
    }
}
class hello1 extends hello {
    void main1(){
        System.out.println("method overriding");
    }
}
public class methodoverriding {
    public static void main(String[] args) {
       hello1 obj=new hello1();
       obj.main1();
    }
}

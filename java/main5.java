public class main5{
    static void myStaticMethod() {
        System.out.println("Static methods can be called without creating objects");
      }
    
      public void myPublicMethod() {
        System.out.println("Public methods must be called by creating objects");
      }
    
      public static void main(String[] args) {
        //Static methods can be called without creating objects
        myStaticMethod();
        //Public methods must be called by creating objects
        main5 Obj=new main5();
        Obj.myPublicMethod(); 
      }
}

public class sample5 {
    int rollNo;
    String name;
    public void appfrom(){
        System.out.println(name);
        System.out.println(rollNo);
    }
    public static void main(String ar[]){
        sample5 obj=new sample5();
        obj.rollNo=10;
        obj.name="vishwa";

        obj.appfrom();
    }
}

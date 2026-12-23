import package2.teacher2;

class teacher{
    int roll_no=708;
     public String t_name="priya";
     protected int age=21;
     private int salary=1000;
     void DisplaySalary(){
        System.out.println(salary);
     }
}
class student extends teacher2 {
    public static void main(String args[]){
        teacher obj=new teacher();
        System.out.println(obj.roll_no);
        System.out.println(obj.t_name);
        System.out.println(obj.age);
        obj.DisplaySalary();

        teacher1 obj1=new teacher1();
        System.out.println(obj1.t1_name);
        System.out.println(obj1.t1_age);
        obj1.display1();

        student obj2=new student();
        System.out.println(obj2.t2_name);
        System.out.println(obj2.age);
        obj2.display();
    }
}
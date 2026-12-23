//constructor
public class sample6 {
    int rollno;
    int mark;
    sample6(int n1,int n2){
        System.out.println("this default constructor");
        rollno=n1;
        mark=n2;
    }
    public static void main(String args[]){
        sample6 obj=new sample6(708,100);
        System.out.println(obj.rollno);
        System.out.println(obj.mark);
    }
}

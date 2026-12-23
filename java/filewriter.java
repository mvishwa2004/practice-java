import java.io.FileWriter;
class filewriter{
    public static void main(String args[]){
        try{
            FileWriter f1=new FileWriter("output.txt",true);
            f1.append("bye");
            f1.close();
            System.out.println("sucess");
        }
        catch(Exception e){
            System.out.println("no error");
        }
    }
}
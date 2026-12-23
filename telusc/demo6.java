class hello{
    void playmusic(){
        System.out.println("play music");
    }
    public String getpen(int n){
    
        if(n>=5){
            return "pen";
        }
        else{
            return "not a pen";
        }

    }
}
public class demo6 {
    public  static void main(String a[]){
        hello obj=new hello();
        obj.playmusic();
        String result=obj.getpen(10);
        System.out.println(result);
    }
}

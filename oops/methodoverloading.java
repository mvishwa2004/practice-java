//METHOD OVERLOADING
class hello{
    void min(int a,int b){
        if(a<b){
            System.out.println("a is minimum");
        }
        else{
            System.out.println("a is maximum");
        }
        
    }
    void min(int a){
            System.out.println(a);
        }
}
class methodoverloading{
    public static void main(String args[]){
        hello obj=new hello();
        obj.min(3,4);
        obj.min(2);
    }
}
class main8{
    public  void main1(int age){
        if(age>=18){
            System.out.println("you are major ");
        }
        else 
        {
            System.out.println("you are minor");
        }
    }
    public static void main2(int age){
        if(age>=18){
            System.out.println("you are major");
        }
        else {
            System.out.println("you are minor");
        }
    }
    public static void main(String args[]){
        main8 obj=new main8();
        obj.main1(21);
        main2(16);
    }
}
class equals{
    public static void main(String args[]){
        String a="vishwa";
        String a1=new String("vishwa");
        System.out.println(a);
        System.out.println(a1);

        //check content
        System.out.println(a.equals(a1));

        //check reference address
        System.out.println(a==a1);
    }    
}
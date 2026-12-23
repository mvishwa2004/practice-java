class sample{
    public static void main1(int n){
        if(n==1){
            System.out.println(1);
        }
        else{
            System.out.println(n);
            main1(n-1);
        }
    }
    public static void main(String args[]){
        main1(10);
    }
}
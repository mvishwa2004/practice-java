class hello{
    public static void main1(int num){
        int i=0;
        int ans=0;
        int temp=num;
        int rem=0;
        while(num!=0){
            rem=num%10;
            num=num/10;
            
            ans=ans+(int)(rem * Math.pow(2, i));
            i++;
        }
        System.out.println(ans);

    }
}
class binary{
    public static void main(String args[]){
        hello obj=new hello();
        obj.main1(1100);
    }
}
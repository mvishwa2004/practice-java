public class armgstrong {
        public static void main(String args[]){
    int n=153;
    int original=n;
    int arm=0;
        

        while(n>0){
            int rem=n%10;
        arm=arm+(rem*rem*rem);
        n=n/10;
        }

    
    if(arm==original){
        System.out.println(original+ ":this armstrong number");
    }
    else{
        System.out.println(original+ ":it is not armgstron number");
    }
}
}

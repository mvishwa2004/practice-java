public class primenumber {
    public static void main(String args[]){
    for(int n=2;n<=100;n++){
       boolean a=true;
    
    for(int i=2;i<=Math.sqrt(n);i++){
        if(n%i==0){
           a=false;
           break;
        }

    }
    if(a){
        System.out.println(n);
    }
}
}
}

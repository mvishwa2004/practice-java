public class sample4 {
    public static void main(String args[]){
        printNatural(10);
    }
    //RECURSION
    public static void printNatural(int n){
        if(n==1){
            System.out.println(1);
        }
        else{
            System.out.println(n);
            printNatural(n-1);
        }
    }
}

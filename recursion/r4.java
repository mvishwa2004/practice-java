// Find sum of first N numbers
public class r4 {
        static int sum = 0;
    public static void nums(int n){
       
        if(n==0){
            System.out.println(sum);
            return;
        }
        
        sum=sum+n;
        nums(n-1);
        
}
    public static void main(String args[]){
        nums(10);

    }
} 
    


// 𝑆=𝑛(𝑛+1)/2



// class Main {
//     public static void main(String[] args) {
//         int n = 10;
//         int sum = n * (n + 1) / 2;

//         System.out.println("Sum of first " + n + " numbers is: " + sum);
//     }
// }
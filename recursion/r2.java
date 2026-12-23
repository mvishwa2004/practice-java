// Print numbers from N to 1
public class r2 {
    public static void nums(int n){
        if(n==10){
            System.out.print(n+" ");
        }
        else{
            nums(n+1);
            System.out.print(n+" ");
        
        }
    }
    public static void main(String args[]){
        nums(1);
    }
}




// class sample{
//     public static void nums(int n){
//     if(n==1){
//             System.out.print(n+" ");
//         }
//         else{
            
//             System.out.print(n+" ");
//             nums(n-1);
            
            
//         }
// }
//     public static void main(String args[]){

        

//         nums(10);
        
//     }
// }

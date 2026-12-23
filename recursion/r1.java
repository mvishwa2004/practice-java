// Print numbers from 1 to N
public class r1 {
    public static void nums(int n){
        if(n==10){
            System.out.println(n);
        }
        else{
            System.out.print(n+" ");
            nums(n+1);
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
//             nums(n-1);
            
//             System.out.print(n+" ");

            
            
//         }
// }
//     public static void main(String args[]){

        

//         nums(10);
        
//     }
// }

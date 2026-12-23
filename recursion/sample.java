// Print numbers from 1 to N
// Print numbers from N to 1
// Find factorial of a number
// Find sum of first N numbers
// Find power of a number (xⁿ)
// Print even numbers up to N
// Print odd numbers up to N
// Find sum of digits of a number
// Reverse a number
// Count number of digits




class sample{
    public static void nums(int n){
    if(n==1){
            System.out.print(n+" ");
        }
        else{
            
            System.out.print(n+" ");
            nums(n-1);
            
            
        }
}
    public static void main(String args[]){

        

        nums(10);
        
    }
}
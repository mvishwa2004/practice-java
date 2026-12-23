public class sample3 {
    public static void main(String args[]){
          int[] arr = {10, 45, 23, 67, 89, 34};
          int first =0;
          int second=0;
        for(int i=0;i<=arr.length-1;i++){
            if(arr[i]>first){
                second=
                first=arr[i];
                
            }
        }
        System.out.print(first);
    }
    
    
}

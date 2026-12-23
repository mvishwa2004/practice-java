public class sample2 {
    public static void main(String args[]){
      int arr[]={1,5,2,5,8,9,9,9,9};
      FindDuplicate(arr);
      CountDuplicate(arr);
      countduplicate1(arr);
        
    }
    public static void FindDuplicate(int[] arr){
    for(int i=0;i<arr.length;i++){
            for(int j=1+i;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println("found duplicate");
                    return;
                }
                
                }
                
            }
        }
    public static void CountDuplicate(int[]arr){
    
    for(int i=0;i<arr.length;i++){
        for(int j=1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                arr[j]=-1;
                
            }
        }
    }
    
}
public static void countduplicate1(int[] arr){
    int count=0;
    for(int i=0;i<arr.length;i++){
       if(arr[i]==-1){
        count++;
       }
        
       
    }
     System.out.println(count);
   
}

}




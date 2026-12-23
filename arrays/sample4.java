public class sample4 {
    public static void main(String args[]){
        int arr[]={1,3,4,5};
        int index=1;
        int add=2;
        for(int i=index;i<arr.length-2;i++){
            arr[i]=add;
        }
       
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}


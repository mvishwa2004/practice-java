class pattern15{
    public static void main(String args[]){
        int[] arr={1,2,3,4,5};
        int index=2;
        for(int i=index;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        for(int j=0;j<arr.length-1;j++){
            System.out.print(arr[j]+" ");
        }
    }
}
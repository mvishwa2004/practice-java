public class sample {
    public static void main(String args[]){
        int n=5;
        int[][] arr=new int[n][n];
        int num=1;
        for(int j=n-1;j>=0;j--){
            for(int i=j;i<n;i++){
                arr[i][j]=num++;
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}


    

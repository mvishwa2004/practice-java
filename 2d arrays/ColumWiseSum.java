class ColumWiseSum {
    public static void main(String args[]) {

        int arr[][] = {{1}, {4,5}, {7,8,9}};

        for(int i = 0; i < arr.length; i++) {   // number of possible columns
            int sum = 0;

            for(int j = 0; j < arr.length; j++) {
                if(arr[j].length > i) {   // check column exists
                    sum = sum + arr[j][i];
                }
            }

            System.out.println("Column " + i + " sum = " + sum);
        }
    }
}

// class ColumWiseSum{
//     public static void main(String args[]){
//         int[][]arr={{1,2,3},{4,5,6},{7,8,9}};
       
//         for(int j=0;j<arr.length;j++){
//              int sum=0;
//             for(int i=0;i<arr.length;i++){
//                 sum=sum+arr[i][j];
//             }
//             System.out.println(sum);
//         }
//     }
// }

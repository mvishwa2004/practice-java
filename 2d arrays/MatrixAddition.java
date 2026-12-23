class MatrixAddition {
    public static void main(String args[]){
        int[][]a={{1,2,3},{1,2,3},{1,2,3}};
        int[][]b={{1,2,3},{1,2,3},{1,2,3}};
        int[][]sum=new int[3][3];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                sum[i][j]=a[i][j]+b[i][j];
                
            }
        }
        for(int i=0;i<sum.length;i++){
            for(int j=0;j<sum[i].length;j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
            
        }
        
    }
    
    
}
// class sample{   
//     public static void main(String args[]){
//         int[][]a={{1},{1,2},{1,2,3}};
//         int[][]b={{1},{1,2,3},{1}};
//         int[][]sum=new int[3][3];
       
//         for(int i=0;i<a.length;i++){
//             for(int j=0;j<sum[i].length;j++){
//                  int x=0;
//         int y=0;
//                 if(j<a[i].length){
//                     x=a[i][j];
//                 }
//                 if(j<b[i].length){
//                     y=b[i][j];
//                 }
//                 sum[i][j]=x+y;
//             }
            

//         }
//         for(int i=0;i<sum.length;i++){
//             for(int j=0;j<sum[i].length;j++){
//                 if(sum[i][j]!=0){
//                     System.out.print(sum[i][j]+" ");
//                 }
                
//             }
//             System.out.println();
//         }


        
//     }
// }
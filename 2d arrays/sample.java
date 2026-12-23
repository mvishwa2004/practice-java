class sample {
    public static void main(String args[]){
         int[][] arr={{1},{2,3},{4,5,6,},{7,8,9,10}};
           int[][] arr1={{1,2,3},{4,5,6,},{7,8,9}};
           int[][] arr2={{1,2,3},{4,5,6,},{7,8,9}};
         print2dArray(arr);
         sum2dArray(arr);
         avg2darray(arr);
         rowwisesum(arr1);
         colwisesum(arr1);
         maximum(arr);
         minimum(arr);
         mincolsum(arr1);
         maxrowsum(arr1);
         evenNumber(arr1);
         oddNumber(arr1);
         MainDiagonal(arr1);
         MatrixIsSquare(arr1);
         PrintUpperTriangular(arr1);
         PrintLowerTriangular(arr1);
         ReverseOrderMatrix(arr1);
         ReverseRowwise(arr1);
         AddTwoMatrix(arr1,arr2);
         TransposeMatrix(arr1);
         TwoMatrixEqual(arr1,arr2);
         InterchangeRows(arr1);
         SearchElement(arr1);
    }
    public static void print2dArray(int[][]arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void sum2dArray(int[][]arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum=sum+arr[i][j];
                
            }
        }
        System.out.println("sum of 2d array:"+sum);
      
    }
    public static void avg2darray(int[][]arr){
        int sum=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum=sum+arr[i][j];
                count++;
            }
        }
        System.out.println("averageof array"+sum/count);
    }
    public static void rowwisesum(int[][]arr1){
        
        System.out.print("row wise sum:");
        for(int i=0;i<arr1.length;i++){
            int sum=0;
            for(int j=0;j<arr1.length;j++){
                sum=sum+arr1[i][j];
            }
            System.out.print(sum+" ");
        }
        System.out.println();
    }
    public static void colwisesum(int [][]arr1){
        
        System.out.print("column wise sum:");
        for(int col=0;col<arr1.length;col++){
            int sum=0;
            for(int row=0;row<arr1.length;row++){
                sum=sum+arr1[row][col];
                
            }
            System.out.print(sum+" ");
        }
        System.out.println();
    }
    public static void maximum(int[][]arr){
        int max=arr[0][0];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
        }
        System.out.println("maximum of 2d array:"+max);
    }
    public static void minimum(int[][]arr){
        int min=arr[0][0];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]<min){
                    min=arr[i][j];
                }
            }
        }
        System.out.println("minimum of 2d array:"+min);
    }
    public static void mincolsum(int[][]arr1){
        int min=Integer.MAX_VALUE;
        for(int col=0;col<arr1.length;col++){
            int sum=0;
            for(int row=0;row<arr1.length;row++){
                sum=sum+arr1[row][col];
            }
            if(min>sum){
                min=sum;
            }
        }
        System.out.println("minimum colum sum:"+min);
    }
    public static void maxrowsum(int[][] arr1){
        int max=0;
        for(int i=0;i<arr1.length;i++){
            int sum=0;
            for(int j=0;j<arr1[i].length;j++){
                sum=sum+arr1[i][j];
                if(max<sum){
                    max=sum;

                }
            }
            
            
        }
        System.out.println("maximum row sum:"+max);
    }
    public static void evenNumber(int[][] arr1){
        int count=0;
        System.out.print("even numer print:");
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1.length;j++){
                if(arr1[i][j]%2==0){
                    System.out.print(arr1[i][j]+" ");
                    count++;
                }
            }
        }

        System.out.println();
        System.out.print("count even number:"+count);
        System.out.println();
    }
    public static void oddNumber(int[][] arr1){
        int count=0;
        System.out.print("odd number print:");
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1.length;j++){
                if(arr1[i][j]%2!=0){
                    System.out.print(arr1[i][j]+" ");
                    count++;
                }
            }
        }

        System.out.println();
        System.out.print("count odd number:"+count);
        System.out.println();
    }
    public static void MainDiagonal(int[][]arr1){
        System.out.print("print main diagonal:");
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){
                if(i==j){
                    System.out.print(arr1[i][j]+" ");
                }
                
            }
           
        }
        System.out.println();
    }
    public static void MatrixIsSquare(int[][]arr1){
        boolean isSquare = true;

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i].length != arr1.length) {
                isSquare = false;
                break;
            }
        }

        if (isSquare) {
            System.out.println("Square Matrix");
        } else {
            System.out.println("Not a Square Matrix");
        }
    }
    public static void PrintUpperTriangular(int[][] arr1){
        System.out.println("PrintUpperTriangular:");
        for(int i=0;i<arr1.length;i++){
        for(int j=0;j<arr1.length;j++){
            if(i<=j){
                System.out.print(arr1[i][j]+" ");
            }
        }
        System.out.println();
       }
    }
    public static void PrintLowerTriangular(int[][]arr1){
        System.out.println("PrintLowerTriangular:");
        for(int i=0;i<arr1.length;i++){
        for(int j=0;j<arr1.length;j++){
            if(i>=j){
                System.out.print(arr1[i][j]+" ");
            }
        }
        System.out.println();
       }
    }
    public static void ReverseOrderMatrix(int[][] arr1){
        System.out.println("print reverse order matrix:");
        
       for(int i=arr1.length-1;i>=0;i--){
        for(int j=arr1.length-1;j>=0;j--){
            System.out.print(arr1[i][j]+" ");
        }
        System.out.println();
       }
    }
    public static void ReverseRowwise(int[][]arr1){
        System.out.println("print row wise reverse:");
        for(int i=0;i<arr1.length;i++){
        for(int j=arr1.length-1;j>=0;j--){
            System.out.print(arr1[i][j]+" ");
        }
        System.out.println();
       }
    }
    public static void AddTwoMatrix(int[][]arr1,int[][]arr2){
        System.out.println("add two matrix:");
        int[][] arr3=new int[arr1.length][arr2.length];
     for(int i=0;i<arr1.length;i++){
        for(int j=0;j<arr1.length;j++){
            arr3[i][j]=arr1[i][j]+arr2[i][j];        
     }
   }
   for(int i=0;i<arr3.length;i++){
    for(int j=0;j<arr3.length;j++){
        System.out.print(arr3[i][j]+" ");
    }
    System.out.println();
   }

    }
    public static void TransposeMatrix(int[][]arr1){
        System.out.println("print transpose matrix:");
        for(int i=0;i<arr1.length;i++){
        for(int j=0;j<arr1.length;j++){
            System.out.print(arr1[j][i]+" ");
        }
        System.out.println();
    } 
    }
    public static void TwoMatrixEqual(int[][] arr1,int[][]arr2){
      
         boolean equal = true;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (arr1[row][col] != arr2[row][col]) {
                    equal = false;
                    break;
                }
            }
        }

        if (equal) {
            System.out.println("Matrices are Equal");
        } else {
            System.out.println("Matrices are Not Equal");
        }  
    }
    public static void InterchangeRows(int[][] arr1){
        System.out.println("Interchange rows of a matrix:");
     for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){

                if(i==j){
                    System.out.print("1"+" ");
                }
                else{
                    System.out.print("0"+" ");
                }
            }
            System.out.println();
        }
   }
   public static void SearchElement(int[][]arr1){
    int key = 5;
        boolean found = false;

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr1[i].length; j++) {

                if (arr1[i][j] == key) {
                   
                    found = true;
                }
            }
        }

        if (found) {
            System.out.println("Element is found");
        }
        else{
            System.out.print("element not found");
        }
   }
}
class MinColSum{
    public static void main(String args[]){
        int[][]arr={{1,2,3},{4,5,6},{7,8,9}};
        int min=Integer.MAX_VALUE;
        for(int col=0;col<arr[0].length;col++){
            int sum=0;
            for(int row=0;row<arr.length;row++){
                sum=sum+arr[row][col];
                
            }
            if(min>sum){
                    min=sum;
                }
        }
        System.out.println(min);
    }
    
}
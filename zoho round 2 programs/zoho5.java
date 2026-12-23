class zoho5{
    public static void main(String args[]){
        int[][] matrix = {
            {1, 2, 3, 4, 6},
            {5, 3, 8, 1, 2},
            {4, 6, 7, 5, 5},
            {2, 4, 8, 9, 4}
        };
        int sum=0;
        int rs=2;
        int re=3;
        int cs=0;
        int ce=4;
        System.out.println("rectangular");
        for(int i=rs;i<=re;i++){
            for(int j=cs;j<=ce;j++){
                System.out.print(matrix[i][j]);
                sum=sum+matrix[i][j];
            }
            System.out.println();
        }
        System.out.println(sum);
    }
}
class MatrixEqual{
    public static void main(String args[]){
        boolean same=true;
        int[][]a={{1,2,3},{4,5,6}};
        int[][]b={{1,2,3},{4,5,6}};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                if(a[i][j]!=b[i][j]){
                     same=false;
                     break;
                }
            }
        }
        if(same){
            System.out.println("equals");
        }
        else{
            System.out.println("not equal");
        }
        
    }
}
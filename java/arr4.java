public class arr4 {
      public static void main(String args[]){
        int[][] a=new int[3][3];
        a[0][0]=133;
        a[0][1]=223;
        a[0][2]=322;
        a[1][0]=232;
        a[1][1]=234;
        a[1][2]=242;
        a[2][0]=242;
        a[2][1]=442;
        a[2][2]=242;
        for(int[] arr:a){
            System.out.print("[");
            for(int j=0;j<a.length;j++){
                System.out.print(arr[j]);
                if(j<arr.length-1){
                    System.out.print(" ");
                }
            }
            System.out.println("]");
        }

    }           
}

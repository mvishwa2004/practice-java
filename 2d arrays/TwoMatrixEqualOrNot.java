public class TwoMatrixEqualOrNot {
     public static void main(String args[]){
   
      int arr1[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int arr2[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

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
}

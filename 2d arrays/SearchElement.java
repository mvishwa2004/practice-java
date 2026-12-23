public class SearchElement {
    public static void main(String args[]) {

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int key = 5;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                if (arr[i][j] == key) {
                   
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

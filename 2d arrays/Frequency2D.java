class Frequency2D {
    public static void main(String args[]) {

        int[][] arr = {
            {1, 2, 3},
            {4, 2, 6},
            {7, 2, 9}
        };

        int element = 9;   // element to search
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if(arr[i][j] == element){
                    count++;
                }
            }
        }

        System.out.println("Frequency of " + element + " is: " + count);
    }
}
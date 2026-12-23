class sample1{
    public static void main(String args[]){
        int[] a = {1,10,20,30,19,18};

        int max = Integer.MIN_VALUE;
        
        int second = Integer.MIN_VALUE;

        for(int i = 0; i < a.length; i++){

            if(a[i] > max){
                second = max;   // old max becomes second
                max = a[i];     // new max
            }
            else if(a[i] > second && a[i] != max){
                second = a[i];
            }
        }

        System.out.println("Second Largest: " + second);
    }
}


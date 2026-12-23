class CountPossNegZero{
    public static void main(String args[]){
        int poss=0;
        int neg=0;
        int zero=0;
        int[][]arr={{1,0,3},{0,-5,6},{7,8,9},{-1,-2,9}};
        
    
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>0)
                    poss++;
                else if(arr[i][j]<0)
                    neg++;
                else
                zero++;


                
            }
        }
        System.out.println(poss);
        System.out.println(neg);
        System.out.println(zero);
        
    }
}
import java.util.Arrays;
class l1{
    public static void main(String args[]){
        int nums[]={1,2,3,4,6,7,8};
        int target=15;
        for(int i=0;i<nums.length;i++){
            for(int j=1+i;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    System.out.println(Arrays.toString(new int[]{i,j}));
                }
            }
        }
    }
    
}
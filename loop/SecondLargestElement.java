import java.util.Arrays;
class SecondLargestElement{
    public static void main(String args[]){
        int[]nums={1,10,20,30,19,18};
        Arrays.sort(nums);
        System.out.println(nums[nums.length-2]);
    }
}
import java.util.Arrays;

class l1 {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {};
    } 

    public static void main(String args[]) {
        l1 obj = new l1();
        int[] nums = {2, 7, 11, 15};
        int target = 26;
        int[] result = obj.twoSum(nums, target);
        System.out.println("output:" + Arrays.toString(result));
    }
}


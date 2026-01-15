package src;

import java.util.Arrays;

public class runningSum {
    public static int[] runningSum(int[] nums) {
        int sum = 0; // creates sum varaible
        for(int i = 0; i < nums.length;i++){ // for loop
            sum += nums[i]; // adds of nums index values to sum
            nums[i] = sum; // replaces the index with the sum + new index value

        }
return nums;



    }

    public static void main(String[] args) {
        int[] nums2 = {2,3,4,5};
        System.out.println(Arrays.toString(runningSum(nums2)));
    }
}

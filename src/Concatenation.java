package src;

import java.util.Arrays;
public class Concatenation {
    public static int[] getConcatenation(int [] nums){
        int [] ans = new int[nums.length * 2]; // creates new array twice as long as original array
       int n= nums.length; // this variable will help us create the second half of the array, by starting where
        // the first one ends
        for(int i = 0; i< nums.length;i++){ // for loop to loop through array
             ans[i] = nums[i]; // fills up first half of answer array
            ans[i +n] = nums[i]; // fills up second half of ans array by starting at n/end of original array length
        }
        return ans;
    }

    public static void main(String[] args) {
        int [] nums = {1,2,3};
        System.out.println(Arrays.toString(getConcatenation(nums)));
    }

}

package src;

public class ShuffleArray {
    public static int [] shuffle(int [] nums, int n){
        int [] ans = new int[2*n]; // creates annswer array, which should be twice the value of n

        for (int i = 0; i < n;i++){
            int x = nums[i]; // collects first half array
            int y = nums[i+n]; // collects second half of array

            ans[2*i] = x; // inserts in even spots of array
            ans[2*i+1] = y; // inserts in odd spots of array



        }
    return ans;
    }
}

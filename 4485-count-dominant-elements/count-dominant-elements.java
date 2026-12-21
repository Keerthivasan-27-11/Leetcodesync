class Solution {
    public int countDominantElements(int[] nums) {
        int count = 0,n = nums.length;
        if (nums.length == 1) {
            count = 1;
        }
        else{ 
        if (nums[0] >= nums[1]) {
                        count++;
                    }
                if (nums[n-1]>=nums[n-2]) {
                    count++;
                }for(int i=1;i<n-1;i++){
                    if (nums[i] >= (float) (nums[i - 1] + nums[i + 1]) / 2) {
                        count++;
                    }
            }}
            return count;
        }
}
class Solution {
    public int searchInsert(int[] nums, int target) {
        int res = -1;
		for(int i = 0;i<nums.length;i++) {
			if(nums[i]==target) {
				res = i;
				break;
			}
			else if(nums[i]>target) {
				res = i;
				break;
			}
		}
		if(res == -1) {
			res = nums.length;
		} return res;
    }
}
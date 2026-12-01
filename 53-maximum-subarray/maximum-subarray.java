class Solution {
    public int maxSubArray(int[] nums) {
        int ending = nums[0];
        int best = nums[0];

        for(int i = 1; i < nums.length; i++) {
            ending = Math.max(nums[i], nums[i] + ending);
            best = Math.max(ending, best);
        }
        return best;
    }
}
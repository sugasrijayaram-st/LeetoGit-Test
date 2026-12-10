class Solution {
    public int maxSubArray(int[] nums) {

        int len = nums.length;

        int maxEnding = nums[0];
        int res = nums[0];

        for(int i = 1; i < len; i++){

            maxEnding = Math.max(maxEnding + nums[i], nums[i]);

            res = Math.max(res,maxEnding);

        }

        return res;
        
    }
}
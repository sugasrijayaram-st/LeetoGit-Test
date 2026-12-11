class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;

        int s = 0, t = 0;

        for(int i = 0; i <= n; i++) s += i;

        for(int i : nums) t += i;

        return s-t;
        
    }
}
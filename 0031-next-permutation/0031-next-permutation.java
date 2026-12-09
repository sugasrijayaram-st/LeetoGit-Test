class Solution {
    public void nextPermutation(int[] nums) {

        int len = nums.length;

        int pivot = -1;

        for(int i = len - 2; i > -1; i--){
            if(nums[i+1] > nums[i]){
                pivot = i;
                break;
            }
        }

        if(pivot == -1){
            reverse(nums,0,len-1);
            return;
        }

        int t = len - 1;

        while(nums[t] <= nums[pivot]){
            t--;
        }

        int temp = nums[pivot];
        nums[pivot] = nums[t];
        nums[t] = temp;

        reverse(nums,pivot+1,len-1);
        
    }

    void reverse(int[] nums, int l, int r){
        while(l < r){
            int temp = nums[l];
            nums[l++] = nums[r];
            nums[r--] = temp;
        }
    }
}
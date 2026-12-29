class Solution {
    public int longestOnes(int[] nums, int k) {
        int max = 0;
        int left = 0;
        int curr0 = 0;
        for (int right = 0; right < nums.length; right++) {
            if(nums[right] == 0){
                curr0++;
            }
            while (k < curr0) {
                if(nums[left] == 0) curr0--;
                left++;
            }
            int diff = right - left + 1;
            max = Math.max(max, diff);
        }
        return max;
    }
}
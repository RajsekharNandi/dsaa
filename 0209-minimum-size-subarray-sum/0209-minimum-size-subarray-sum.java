class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0;
        int left = 0;
        int n = nums.length;
        int k = 0;
        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            while(sum>=target){
                 k = (right-left)+1;
                 k = Math.min(k,n);
                 n = k;
                 sum -= nums[left];
                 left++;
            }
        }
        return k;
        
    }
}



class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        
        while (left < right) {
            int current_sum = numbers[right] + numbers[left];
            
            if (current_sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (current_sum < target) {
                left++;
            } else {
                right--;
            }
        }
        
        return new int[]{};
    }
}

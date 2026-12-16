import java.util.Arrays;

class Solution {
    public int search(int[] nums, int target) {
        int k = Arrays.binarySearch(nums, target);
        return k >= 0 ? k : -1;
    }
}

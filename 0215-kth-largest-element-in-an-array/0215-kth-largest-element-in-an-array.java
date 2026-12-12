class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int x:nums){
            minHeap.add(x);
        }
        for(int i = 0; i<nums.length-k;i++){
            minHeap.poll();
        }
        return minHeap.poll();
        
      
    }
}
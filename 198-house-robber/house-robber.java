class Solution {
    public int rob(int[] nums) {
        int prev = 0;
        int curr = 0;
        for(int x : nums){
            int temp = curr;
            curr = Math.max(curr, prev+x);
            prev = temp;

        }
        return curr;
        
    }
}
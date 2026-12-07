class Solution {
    public int singleNumber(int[] nums) {
        int n = 0;
        int m = 0;
        for (final int num : nums) {
            n ^= (num & ~m);
            m ^= (num & ~n);
        }
        return n;
    }
}
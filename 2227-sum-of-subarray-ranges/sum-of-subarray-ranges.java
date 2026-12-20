class Solution {
    public long subArrayRanges(int[] nums) {
        return sumContributions(nums, 1) + sumContributions(nums, -1);
    }

    private long sumContributions(int[] nums, int sign) {
        int n = nums.length, top = 0;
        int[] stack = new int[n + 1];
        stack[0] = -1;
        long total = 0;

        for (int r = 0; r <= n; r++) {
            while (top > 0 && (r == n || (long) nums[stack[top]] * sign <= (long) nums[r] * sign)) {
                int i = stack[top--];
                int l = stack[top];
                total += (long) nums[i] * sign * (i - l) * (r - i);
            }
            stack[++top] = r;
        }
        return total;
    }
}
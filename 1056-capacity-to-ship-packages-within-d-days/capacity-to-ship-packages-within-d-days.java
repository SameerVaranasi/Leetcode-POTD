class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);   
            high += w;                
        }

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (possible(weights, days, mid)) {
                high = mid;           
            } else {
                low = mid + 1;        
            }
        }
        return low;
    }

    private boolean possible(int[] weights, int days, int k) {
        int dayCount = 1, load = 0;
        for (int w : weights) {
            if (load + w > k) {
                dayCount++;
                load = 0;
            }
            load += w;
        }
        return dayCount <= days;
    }
}
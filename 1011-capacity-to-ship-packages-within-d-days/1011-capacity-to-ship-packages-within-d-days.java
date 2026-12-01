class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int start = 0;
        int end = 0;

        // Find minimum and maximum possible capacity
        for (int weight : weights) {
            start = Math.max(start, weight);
            end += weight;
        }

        int ans = end;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int requiredDays = 1;
            int currentLoad = 0;

            // Check how many days are required
            for (int weight : weights) {

                if (currentLoad + weight > mid) {
                    requiredDays++;
                    currentLoad = 0;
                }

                currentLoad += weight;
            }

            if (requiredDays > days) {
                // Capacity is too small
                start = mid + 1;
            } else {
                // Capacity works, try smaller
                ans = mid;
                end = mid - 1;
            }
        }

        return ans;
    }
}
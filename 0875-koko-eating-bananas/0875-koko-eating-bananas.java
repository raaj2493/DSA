class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int start = 1;
        int end = 0;

        // Find maximum pile
        for (int pile : piles) {
            end = Math.max(end, pile);
        }

        int ans = end;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Calculate total hours
            long totalHours = 0;

            for (int pile : piles) {
                totalHours += (pile + (long) mid - 1) / mid;
            }

            if (totalHours > h) {
                // Speed is too slow
                start = mid + 1;
            } else {
                // Speed works, try a smaller speed
                ans = mid;
                end = mid - 1;
            }
        }

        return ans;
    }
}
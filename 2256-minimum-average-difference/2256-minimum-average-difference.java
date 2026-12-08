
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Calculate total sum of array
        long totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        // Store left side sum
        long leftSum = 0;

        // Initially minimum difference is very large
        long minDiff = Long.MAX_VALUE;

        // Store the answer index
        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Add current element to left sum
            leftSum += nums[i];

            // Calculate left side average
            long leftAvg = leftSum / (i + 1);

            // Calculate right side average
            long rightAvg = 0;

            // If right side has elements
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference and answer
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}

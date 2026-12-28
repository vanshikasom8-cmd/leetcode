
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Difference array
        int[] diff = new int[n + 1];

        // Mark the range covered by existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int ans = 0;

        // Calculate prefix sum
        for (int i = 0; i < n; i++) {
            count += diff[i];

            // If current position is not illuminated
            if (count == 0) {
                ans++;

                // New bulb covers current and next 2 positions
                count = 1;
                diff[Math.min(n, i + 3)]--;
            }
        }

        return ans;
    }
}

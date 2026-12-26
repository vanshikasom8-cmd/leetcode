
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        // Initially all bulbs are OFF
        boolean[] arr = new boolean[101];

        // Toggle each bulb
        for (int bulb : bulbs) {
            arr[bulb] = !arr[bulb];
        }

        // Store bulbs which are ON
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}

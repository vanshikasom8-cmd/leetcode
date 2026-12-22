
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store only non-zero frequencies
        ArrayList<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // If distinct characters are already <= k
        if (list.size() <= k) {
            return 0;
        }

        // Sort frequencies
        Collections.sort(list);

        int ans = 0;

        // Delete characters with smallest frequency
        while (list.size() > k) {
            ans += list.get(0);
            list.remove(0);
        }

        return ans;
    }
}

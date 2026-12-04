
class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        // Check each index from left to right
        for (int i = 0; i < n; i++) {

            // Compare current character with its mirror character
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i; // Return the first matching index
            }
        }

        // If no matching index is found
        return -1;
    }
}

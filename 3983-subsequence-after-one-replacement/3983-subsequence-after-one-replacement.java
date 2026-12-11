
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        // Agar s ki length zyada hai, answer false
        if (n > m) {
            return false;
        }

        int without = 0;
        int with = 0;

        // t ke har character ko check karo
        for (int j = 0; j < m; j++) {

            // Replacement use karne ke baad matching
            if (with < n && s.charAt(with) == t.charAt(j)) {
                with++;
            }

            // Ek replacement use karne ka chance
            with = Math.max(with, without + 1);

            // Normal matching without replacement
            if (without < n && s.charAt(without) == t.charAt(j)) {
                without++;
            }
        }

        return with >= n;
    }
}

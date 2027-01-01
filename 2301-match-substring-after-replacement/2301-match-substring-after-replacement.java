
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store all allowed replacements
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            // Compare characters
            for (int j = 0; j < m; j++) {

                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if (a != b && !map[b][a]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}

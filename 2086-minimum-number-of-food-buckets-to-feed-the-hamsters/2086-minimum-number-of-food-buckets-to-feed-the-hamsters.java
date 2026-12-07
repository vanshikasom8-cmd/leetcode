
class Solution {
    public int minimumBuckets(String hamsters) {

        int count = 0;
        int n = hamsters.length();

        for (int i = 0; i < n; i++) {

            // Check only hamster positions
            if (hamsters.charAt(i) == 'H') {

                // If left side already has a bucket,
                // this hamster is already fed
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }

                // Try to place bucket on the right side
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {

                    // Place bucket on right
                    hamsters = hamsters.substring(0, i + 1)
                            + "B" + hamsters.substring(i + 2);

                    count++;
                }

                // Otherwise, try to place bucket on left side
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {

                    hamsters = hamsters.substring(0, i - 1)
                            + "B" + hamsters.substring(i);

                    count++;
                }

                // No empty position available
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}


class Solution {

    long[] m, b;
    boolean[] used;
    long[] x;
    int size;

    long evaluate(int node, long val) {
        return m[node] * val + b[node];
    }

    void insert(int node, int l, int r, long slope, long intercept) {

        if (!used[node]) {
            used[node] = true;
            m[node] = slope;
            b[node] = intercept;
            return;
        }

        int mid = (l + r) / 2;

        boolean left = slope * x[l] + intercept
                < evaluate(node, x[l]);

        boolean middle = slope * x[mid] + intercept
                < evaluate(node, x[mid]);

        if (middle) {
            long temp = m[node];
            m[node] = slope;
            slope = temp;

            temp = b[node];
            b[node] = intercept;
            intercept = temp;
        }

        if (l == r) return;

        if (left != middle) {
            insert(node * 2, l, mid, slope, intercept);
        } else {
            insert(node * 2 + 1, mid + 1, r, slope, intercept);
        }
    }

    long query(int node, int l, int r, int pos) {

        long ans = used[node]
                ? evaluate(node, x[pos])
                : Long.MAX_VALUE / 4;

        if (l == r) return ans;

        int mid = (l + r) / 2;

        if (pos <= mid) {
            return Math.min(ans,
                    query(node * 2, l, mid, pos));
        } else {
            return Math.min(ans,
                    query(node * 2 + 1, mid + 1, r, pos));
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] q = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            q[i + 1] = q[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {

            java.util.Arrays.fill(curr, INF);

            size = n - t + 1;

            x = new long[size];

            for (int i = t; i <= n; i++) {
                x[i - t] = p[i] + (long) k * t;
            }

            m = new long[4 * size + 5];
            b = new long[4 * size + 5];
            used = new boolean[4 * size + 5];

            for (int i = t; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    insert(1, 0, size - 1,
                            -q[j], prev[j]);
                }

                long best = query(1, 0, size - 1, i - t);

                curr[i] = (p[i] + (long) k * t) * q[i]
                        + best;
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}

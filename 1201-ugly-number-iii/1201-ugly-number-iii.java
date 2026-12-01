
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        // Binary search ki starting aur ending range
        long low = 1;
        long high = 2000000000L;

        // a, b aur c ke common multiples find karna
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        // Binary search
        while (low < high) {

            // Middle value find karna
            long mid = low + (high - low) / 2;

            // mid tak a, b aur c se divisible numbers count karna
            // Inclusion-Exclusion Principle use kiya hai
            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            // Agar ugly numbers ki count n se kam hai
            // toh answer right side mein hoga
            if (count < n) {
                low = mid + 1;
            }

            // Agar count n ya usse zyada hai
            // toh answer left side mein search karenge
            else {
                high = mid;
            }
        }

        // Low hi nth ugly number hai
        return (int) low;
    }

    // GCD (Greatest Common Divisor) find karna
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // LCM (Least Common Multiple) find karna
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}

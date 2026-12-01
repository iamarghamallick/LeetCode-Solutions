class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1L;
        long right = 2000000000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            long count = mid / a + mid / b + mid / c
                    - mid / lcm(a, b) - mid / lcm(b, c) - mid / lcm(c, a)
                    + mid / lcm(lcm(a, b), c);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
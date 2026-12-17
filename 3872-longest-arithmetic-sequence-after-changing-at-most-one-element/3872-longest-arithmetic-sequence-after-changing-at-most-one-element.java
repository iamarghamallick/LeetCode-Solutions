class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        long[] diff = new long[n];
        int[] left = new int[n];
        int[] right = new int[n];

        // Build difference array
        for (int i = 1; i < n; i++) {
            diff[i] = (long) nums[i] - nums[i - 1];
        }

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Consecutive equal differences ending at i
        for (int i = 2; i < n; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Consecutive equal differences starting at i
        for (int i = n - 2; i >= 1; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Extend an existing arithmetic subarray
        // by modifying one adjacent element
        int ans = Math.min(
            n, Arrays.stream(left).max().getAsInt() + 2
        );

        // Try modifying each interior element
        for (int i = 1; i < n - 1; i++) {
            long s = diff[i] + diff[i + 1];

            if (s % 2 != 0) continue;

            long d = s / 2;

            int l = i >= 2 && diff[i - 1] == d
                    ? left[i - 1] : 0;

            int r = i + 2 < n && diff[i + 2] == d
                    ? right[i + 2] : 0;

            ans = Math.max(ans, l + 3 + r);
        }

        return ans;
    }
}
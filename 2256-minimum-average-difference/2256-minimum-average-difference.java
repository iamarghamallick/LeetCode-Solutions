class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long left = leftSum / (i + 1);
            long right = (i == n - 1)
                    ? 0
                    : (total - leftSum) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < minDiff) {
                minDiff = diff;
                index = i;
            }
        }

        return index;
    }
}
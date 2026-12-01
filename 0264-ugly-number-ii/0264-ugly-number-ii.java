class Solution {
    public int nthUglyNumber(int n) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        HashSet<Long> set = new HashSet<>();

        pq.offer(1L);
        set.add(1L);
        long curr = 1L;

        while (n-- > 0) {
            curr = pq.poll();
            long[] next = new long[] { curr * 2, curr * 3, curr * 5 };
            for (long num : next) {
                if (!set.contains(num)) {
                    pq.offer(num);
                    set.add(num);
                }
            }
        }

        return (int) curr;
    }
}
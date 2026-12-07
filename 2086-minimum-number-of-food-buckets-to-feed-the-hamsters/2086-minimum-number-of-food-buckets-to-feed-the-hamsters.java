class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        boolean[] food = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if ((i - 1 >= 0 && food[i - 1]) || (i + 1 < n && food[i + 1])) {
                    continue;
                } else if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    food[i + 1] = true;
                    count++;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    food[i - 1] = true;
                    count++;
                } else {
                    return -1;
                }
            }
        }

        return count;
    }
}
class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        int ans = 0;

        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        Arrays.sort(count);

        for (int i = 0; i < 26 - k; i++) {
            ans += count[i];
        }

        return ans;
    }
}
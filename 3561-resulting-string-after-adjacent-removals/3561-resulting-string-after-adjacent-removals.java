class Solution {
    public String resultingString(String s) {
        Deque<Integer> st = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (!st.isEmpty()) {
                int top = st.peek();
                int diff = Math.abs(top - (ch - 'a'));

                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(ch - 'a');
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append((char) (st.pop() + 'a'));
        }

        return ans.reverse().toString();
    }
}
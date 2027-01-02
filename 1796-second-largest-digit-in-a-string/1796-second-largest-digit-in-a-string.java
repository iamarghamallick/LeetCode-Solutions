class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int d = ch - '0';
                if (d > a) {
                    b = a;
                    a = d;
                } else if (d < a && d > b) {
                    b = d;
                }
            }
        }

        return a == b ? -1 : b;
    }
}
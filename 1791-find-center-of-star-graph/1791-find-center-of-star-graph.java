class Solution {
    public int findCenter(int[][] edges) {
        int ui = edges[0][0];
        int vi = edges[0][1];
        int uj = edges[1][0];
        int vj = edges[1][1];

        if (ui == uj || ui == vj) {
            return ui;
        }

        return vi;
    }
}
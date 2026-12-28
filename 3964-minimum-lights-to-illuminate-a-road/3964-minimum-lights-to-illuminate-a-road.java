class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] bulbs = new boolean[n];

        int visible = -1;

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                visible = Math.max(visible, i + lights[i]);
            }
            if (visible > 0 && i <= visible) {
                bulbs[i] = true;
            }
        }

        visible = n;

        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) {
                visible = Math.min(visible, i - lights[i]);
            }
            if (visible < n && i >= visible) {
                bulbs[i] = true;
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!bulbs[i]) {
                if (i + 1 < n) {
                    bulbs[i] = true;
                    bulbs[i + 1] = true;
                    if (i + 2 < n) {
                        bulbs[i + 2] = true;
                    }
                } else {
                    bulbs[i] = true;
                }

                count++;
            }
        }

        return count;
    }
}
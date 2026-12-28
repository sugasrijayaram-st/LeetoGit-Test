class Solution {
    public int minLights(int[] lights) {

        int len = lights.length;

        int v = 0;

        int start = 0;
        int end = 0;

        int reach = -1;

        for (int i = 0; i < len; i++) {

            if (lights[i] > 0) {

                v = lights[i];
                start = Math.max(0, i - v);
                end = Math.min(len - 1, i + v);

                reach = Math.max(reach, end);

            }

            if (i <= reach && lights[i] == 0) {
                lights[i] = -1;
            }

        }
        reach = len;

        for (int i = len - 1; i >= 0; i--) {

            if (lights[i] > 0) {

                v = lights[i];
                start = Math.max(0, i - v);
                end = Math.min(len - 1, i + v);

                reach = Math.min(reach, start);

            }

            if (i >= reach && lights[i] == 0) {
                lights[i] = -1;
            }

        }

        int res = 0;

        for (int j = 0; j < len; j++) {
            if (lights[j] != 0) {
                continue;
            }
            if (j + 1 < len && lights[j + 1] <= 0) {
                j++;
            }

            res++;
            start = Math.max(0, j - 1);
            end = Math.min(len - 1, j + 1);

            while (start <= end) {
                lights[start++] = -1;
            }

        }

        return res;

    }
}
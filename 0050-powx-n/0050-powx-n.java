class Solution {
    public double myPow(double x, int n) {

        long N = n; 

        if (N < 0) {
            N = -N;
        }

        double ans = pow(x, N);

        return n < 0 ? 1.0 / ans : ans;

    }

    private double pow(double x, long n) {

        if (n == 0)
            return 1.0;

        double half = pow(x, n / 2);

        double sq = half * half;

        if (n % 2 == 0)
            return sq;

        return sq * x;

    }
}
class Solution {
    public double myPow(double x, int n) {
       if (n == 0) return 1.0;
        if (x == 0) return 0.0;

        long N = n;

        double result = Math.exp(N * Math.log(Math.abs(x)));

        if (x < 0 && (N % 2 != 0)) {
            result = -result;
        }

        return result;
    }
}
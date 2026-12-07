class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        boolean negative = exp < 0;
        if (negative) {
            exp = -exp;
        }

        double result = 1.0;
        double base = x;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }
        return negative ? 1.0 / result : result;
    }
}
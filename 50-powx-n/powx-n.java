class Solution {
    public double myPow(double x, int n) {
        long power = n;

        if (power < 0) {
            power = -power;
            return 1.0 / calculate(x, power);
        }

        return calculate(x, power);
    }

    private double calculate(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half = calculate(x, n / 2);
        double result = half * half;

        if (n % 2 == 0) {
            return result;
        }

        return x * result;
    }
}
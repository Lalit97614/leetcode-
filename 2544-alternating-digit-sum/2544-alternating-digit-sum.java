class Solution {
    public int alternateDigitSum(int n) {
        int sum =0;
        int t = (int )Math.log10(n);
        int sign = 1;
         while (n > 0) {
            int c = n/(int)Math.pow(10,t);
            sum += sign*c;
            sign *= -1;
            n = n%(int) Math.pow(10,t);
            t--;
        }
        return sum;
    }
}
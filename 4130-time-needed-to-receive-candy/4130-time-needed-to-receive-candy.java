class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int t = 0;
        while (numChildren > 0) {
            int count = 0;
            if (numAdults >= 4) {
                numAdults -= 4;
            } else {
                count = 4-numAdults;
                numAdults = 0;
            }
            if (numChildren + 1 > count + 8) {
                numChildren -= count + 8;
            } else {
                break;
            }
            t += 5;
        }
        return t;
    }
}
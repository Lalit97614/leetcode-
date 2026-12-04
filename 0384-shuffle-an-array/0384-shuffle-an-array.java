class Solution {
    Random rand = new Random();
    int[] ans;

    public Solution(int[] nums) {
        ans = nums.clone();
    }

    public int[] reset() {
        return ans.clone();
    }

    public int[] shuffle() {
        int[] temp = ans.clone();
        int n = temp.length;

        for (int i = 0; i < n; i++) {
            int t = i + rand.nextInt(n - i);

            int x = temp[i];
            temp[i] = temp[t];
            temp[t] = x;
        }

        return temp;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */
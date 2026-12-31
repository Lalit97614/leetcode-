class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int []fre =new int [26];
        for(int i =0;i<word.length();i++){
            fre[word.charAt(i)-'a']++;
        }
        int sum=0;
        for(int i =0;i<limits.length;i++){
            int l=limits[i];
            int ch = chars.charAt(i)-'a';
            sum+=Math.min(l,fre[ch]);
        }
        return sum;
    }
}
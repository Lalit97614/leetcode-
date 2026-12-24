class Solution {
    public long appealSum(String s) {
        int n =s.length();
       int []left = new int[n];
       int []temp = new int[26];
       Arrays.fill(temp,-1);
       for(int i =0;i<n;i++){
          int ch = s.charAt(i)-'a';
          left[i]=temp[ch];
          temp[ch]=i;
       }

       long sum =0;
       for(int i=0;i<n;i++){
        sum +=((long)i-left[i])*(n-i);
       }
      return sum ;
    }
}
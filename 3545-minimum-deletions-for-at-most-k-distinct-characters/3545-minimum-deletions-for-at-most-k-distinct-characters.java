class Solution {
    public int minDeletion(String s, int k) {
      int sum =s.length();
      int []count = new int[26];
      for(int i =0;i<s.length();i++){
        count[s.charAt(i)-'a']++;
      }  
      Arrays.sort(count);
      
     int i=25;
      while(k>0&&i>=0){
          sum = sum-count[i];
          i--;
          k--;
      }
      return sum;
    }
}
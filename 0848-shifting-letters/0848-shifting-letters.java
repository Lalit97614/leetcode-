class Solution {
    public String shiftingLetters(String s, int[] shifts) {
      long sum =0;
      for(int i=0;i<shifts.length;i++){
        sum+=(long)shifts[i];
      }  
      StringBuilder sb = new StringBuilder(s);
      for(int i =0;i<s.length();i++){
        long t = ((long)sb.charAt(i)+sum)-(long)'a';
        long temp = t%26;
        sb.setCharAt(i,(char)(temp+'a'));
        sum-=(long)shifts[i];
      }
      return sb.toString();
    }
}
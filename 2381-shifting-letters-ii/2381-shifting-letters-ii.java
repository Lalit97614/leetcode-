class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
      int n = s.length();
      int diff[]=new int[n+1];
      for(int i=0;i<shifts.length;i++){
        if(shifts[i][2]==1){
            diff[shifts[i][0]]+=1;
            diff[shifts[i][1]+1]-=1;
        }
        else {
            diff[shifts[i][0]]-=1;
            diff[shifts[i][1]+1]+=1;
        }
      } 
      for(int i =1;i<diff.length;i++){
      diff[i]=diff[i]+diff[i-1];
      } 
      StringBuilder sb = new StringBuilder();
      for(int i =0;i<n;i++){
        int t = s.charAt(i)-'a';
        sb.append((char)(((diff[i]%26+26+t)%26)+'a'));
      }
      return sb.toString();
    }
}
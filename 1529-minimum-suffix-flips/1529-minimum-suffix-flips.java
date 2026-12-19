class Solution {
    public int minFlips(String target) {
        StringBuilder sb = new StringBuilder();
        char ch =' ';
        for(int i=0;i<target.length();i++){
          if(ch==target.charAt(i)){
            continue;
          }
          else {
            if(i!=0){
                sb.append(ch);
            }
            ch=target.charAt(i);
          }
        }
      sb.append(ch);
      if(sb.toString().charAt(0)=='0') {
        return sb.length()-1;
      }
      return sb.length();
    }
}
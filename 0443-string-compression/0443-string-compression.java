class Solution {
    public int compress(char[] chars) {
        int count =0;
        int t=0;
        char ch = ' ';
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<chars.length;i++){
              if(ch==chars[i]){
                t++;
              }
              else{
                if(t==1){
                    count+=1;
                    sb.append(ch);
                }
                else if(t>1){
                    count+=1+String.valueOf(t).length();
                    sb.append(ch);
                    sb.append(String.valueOf(t));
                }
                t=1;
                ch=chars[i];
              }
        }
         if(t==1){
            count+=1;
           sb.append(ch); 
          }
         else {
          count+=1+String.valueOf(t).length();
          sb.append(ch);
          sb.append(String.valueOf(t));
         }
         String s = sb.toString();
         for(int i=0;i<s.length();i++){
            chars[i]=s.charAt(i);
         }
         return count;
    }
}
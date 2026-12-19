class Solution {
     public void helper(StringBuilder sb){
        int count =0;
        char ch =' ';
        StringBuilder sb2 = new StringBuilder();
        for(int i =0;i<sb.length();i++){
            if(ch==sb.charAt(i)){
                count++;
            }
            else{
                if(count>0){
                   sb2.append(String.valueOf(count));
                   sb2.append(ch);
                }
               count =1;
               ch = sb.charAt(i) ;
            }

        }
        sb2.append(String.valueOf(count));
        sb2.append(ch);
         sb.delete(0, sb.length());
         sb.append(sb2.toString());
     }
    public void Count(int n ,StringBuilder sb){
        if(n==1){
            sb.append('1');
            return ;
        }
         Count (n-1,sb);
         helper(sb);
    }
    public String countAndSay(int n) {
        StringBuilder sb = new StringBuilder();
        Count(n,sb);
       return sb.toString();
    }
}
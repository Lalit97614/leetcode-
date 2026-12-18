class Solution {
    public boolean match(String s ,String p){
        int i=0;
        int j=0;
        while(i<s.length()){
            if(j<p.length()&&s.charAt(i)==p.charAt(j)){
              j++;
            }
            else if(Character.isUpperCase(s.charAt(i))){
                return false;
            }
            i++;
        }
        if(j==p.length()) return true ;
        return false;
    }
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> ans = new ArrayList<>();
        for(int i=0;i<queries.length;i++){
           ans.add(match(queries[i],pattern));
        }
        return ans;
    }
}
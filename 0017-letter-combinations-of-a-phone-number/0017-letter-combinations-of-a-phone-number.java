class Solution {
    public void solve(Map<Character,String> map,int ind ,List<String> ans,StringBuilder sb,String digit ){
        if(digit.length()==ind){
            ans.add(sb.toString());
            return ;
        }
        String s = map.get(digit.charAt(ind));
        for(int i=0;i<s.length();i++ ){
            sb.append(s.charAt(i));
            solve(map,ind+1,ans,sb,digit);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
       Map<Character,String> map = new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int n = digits.length();
        solve(map,0,ans,sb,digits);
        return ans ;
    }
}
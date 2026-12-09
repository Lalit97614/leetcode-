class Solution {
    public boolean helper(String t1 ,String sub ,HashMap<Character,HashSet<Character>> map){
        for(int i =0;i<t1.length();i++){
            char ch1 =t1.charAt(i) ;
            char ch2 = sub.charAt(i) ;
            if(ch1!=ch2){
                if(map.containsKey(ch2)){
                    if(!map.get(ch2).contains(ch1)){
                        return false  ;
                     }
                }
                else {
                    return false ;
                }
            }
        }
        return true ;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       int n = s.length();
       int m = sub.length();
       HashMap<Character,HashSet<Character>> map = new HashMap<>();
       for(int i =0;i<mappings.length;i++){
        map.putIfAbsent(mappings[i][0],new HashSet<>());
        map.get(mappings[i][0]).add(mappings[i][1]);
       }
       for(int i=0;i<n-m+1;i++){
           String temp = s.substring(i,i+m);
           boolean flag = helper(temp,sub,map);
           if(flag){
            return true ;
           }
       }
       return false ;
    }
}
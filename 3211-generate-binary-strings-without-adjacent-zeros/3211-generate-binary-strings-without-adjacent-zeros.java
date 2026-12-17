class Solution {

    public void count(List<String> list,int n ,String s,boolean flag){
       if(s.length()==n){
        list.add(s);
        return ;
       }
       if(s.length()>n){
        return ;
       }
       count(list,n,s+"1",false);
        if (flag==false) {
            count(list,n,s+"0",true);
        }
    }
    public List<String> validStrings(int n) {
       List<String> list = new ArrayList<>();
        count(list,n,"",false);
        return list;
    }
}
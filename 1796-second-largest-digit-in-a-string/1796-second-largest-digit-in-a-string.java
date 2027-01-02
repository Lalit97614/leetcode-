class Solution {
    public int secondHighest(String s) {
        int firstLargest=-1;
        int secondLargest=-1;
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            if(ch>='0'&&ch<='9'){
                int t =ch-'0' ;
                if(t>firstLargest){
                    secondLargest=firstLargest;
                    firstLargest=t;
                }
                else if(t!=firstLargest&&t>secondLargest){
                    secondLargest=t;
                }
            }
        }
        return secondLargest;
    }
}
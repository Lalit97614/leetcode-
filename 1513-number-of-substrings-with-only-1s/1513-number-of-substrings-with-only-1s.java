class Solution {
    public int numSub(String s) {
    long count =0;
    int temp=0;
    for(int i=0;i<s.length();i++)  {
        char ch = s.charAt(i);
        if(ch=='1'){
            temp++;
        }
        else {
            count += (long)temp * (temp+1)/2;
            count=count%1000000007;
            temp=0;
        }
    }
    if(temp!=0) {
        count += (long)temp * (temp+1)/2;
        count=count%1000000007;
    } 
      return (int)count;
    }
}
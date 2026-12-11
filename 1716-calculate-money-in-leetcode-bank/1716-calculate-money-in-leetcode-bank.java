class Solution {
    public int totalMoney(int n) {
     int sum =0;
     int t=0;
     while(n>0){
        if(n>=7){
            n=n-7;
            sum+=(28)+7*t;
            t++;
        }
        else {
             sum+=((n*(n+1))/2)+n*t;
             t++;
             n=0;
        }
        
     }
     return sum ;
    }
}
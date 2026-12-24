class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
     int []left = new int[n] ;
     int []right = new int[n];
     int []temp=new int[26];
     Arrays.fill(temp,-1);
     for(int i =0;i<n;i++){
       int ch = s.charAt(i)-'A';
       left[i]=temp[ch];
       temp[ch]=i;
     }  

     Arrays.fill(temp,n);
     for(int i =n-1;i>=0;i--){
       int ch = s.charAt(i)-'A';
       right[i]=temp[ch];
       temp[ch]=i;
     }  

     long sum =0;
     for(int i =0;i<s.length();i++){
        sum+=((long)i-left[i])*((long)right[i]-i);
     }
     return (int)sum;
    }
}
class Solution {
    public int findMinDifference(List<String> timePoints) {
     long []arr = new long[timePoints.size()];
     int i =0;
     for(String s :timePoints){
        long hourMin= Long.valueOf(s.substring(0,2));
        long minMin= Long.valueOf(s.substring(3,5));
        arr[i++]=(hourMin*60)+minMin;
     }  
      Arrays.sort(arr);
      long min =Long.MAX_VALUE;
      for(int j=0;j<arr.length-1;j++){
        long time =arr[j+1]-arr[j];
         min = Math.min(min,time);
      }
      long t = 1440+arr[0]-arr[arr.length-1];
      min = Math.min(t,min);
      return (int)min;
    }
}
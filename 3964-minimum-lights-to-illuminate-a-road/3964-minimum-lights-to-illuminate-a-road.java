class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }
        lights[0]=diff[0];
        for(int i=1;i<n;i++){
            lights[i]=diff[i]+lights[i-1];
        }
        int count =0;
        int t =0;
        for(int i =0;i<n;i++){
           if(lights[i]==0){
            t++;
           }
           else {
              count+=((t+2)/3);
              t=0;
           }
        }
        count+=((t+2)/3);
       return count;
    }
}
class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
       int [][]cost = new int[n][n];
       for(int i =0;i<n;i++){
        Arrays.fill(cost[i],Integer.MAX_VALUE);
        cost[i][i]=0;
       }
       for(int i =0;i<edges.length;i++){
         cost[edges[i][0]][edges[i][1]]=edges[i][2];
         cost[edges[i][1]][edges[i][0]]=edges[i][2];
       }
       for(int k =0;k<n;k++){
        for(int i=0;i<n;i++ ){
            for(int j=0;j<n;j++){
                if(cost[i][k]==Integer.MAX_VALUE||cost[k][j]==Integer.MAX_VALUE){
                    continue;
                }
               cost[i][j]= Math.min(cost[i][j],cost[i][k]+cost[k][j]);
            }
        }
       }

       int inComing[]=new int[n];
       for(int i =0;i<n;i++){
        for(int j=0;j<n;j++){
            if(i!=j&&cost[i][j]<=distanceThreshold){
                inComing[i]++;
            }
        }
       }
       int min = Integer.MAX_VALUE;
        int ind = -1;
        for (int i = 0; i < n; i++) {
            if (inComing[i] <= min) {
                min = inComing[i];
                ind = i;
            }
        }
        return ind;
    }
}
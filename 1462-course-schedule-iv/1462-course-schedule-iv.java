class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        int n = numCourses;
        int [][]cost = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(cost[i],Integer.MAX_VALUE);
            cost[i][i]=0;
        }
        for(int i =0;i<prerequisites.length;i++){
            cost[prerequisites[i][0]][prerequisites[i][1]]=1;
        }
        for(int k=0;k<n;k++){
            for(int i =0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(cost[i][k]==Integer.MAX_VALUE||cost[k][j]==Integer.MAX_VALUE){
                        continue;
                    }
                    cost[i][j]=Math.min(cost[i][k]+cost[k][j],cost[i][j]);
                }
            }
        }

        List<Boolean> arr = new ArrayList<>();
        for(int i =0;i<queries.length;i++){
            if(cost[queries[i][0]][queries[i][1]]!=Integer.MAX_VALUE){
            arr.add(true);
            }
            else {
                arr.add(false);
            }
        }
       return arr;
    }
}
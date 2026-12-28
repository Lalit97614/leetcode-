class Pair{
    int row ;
    int col;
    int obs;
    Pair(int row ,int col,int obs){
        this.row =row;
        this.col=col;
        this.obs=obs;
    }
}
class Solution {
    public int minimumObstacles(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int [][]cost = new int[n][m];
        for(int []key:cost){
            Arrays.fill(key,Integer.MAX_VALUE);
        }
        int []rowArray={-1,0,1,0};
        int []colArray={0,1,0,-1};
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(a.obs,b.obs);
        });
        pq.add(new Pair(0,0,grid[0][0]));
        cost[0][0]=grid[0][0];
        while(!pq.isEmpty()){
            Pair p=pq.remove();
            int row =p.row ;
            int col=p.col;
            int obs=p.obs;
            if(row==n-1&&col==m-1){
                return obs;
            }
            for(int i =0;i<4;i++){
               int newRow = row+rowArray[i];
               int newCol = col+colArray[i];
               if(newRow>=0&&newRow<n&&newCol>=0&&newCol<m){
                if(cost[newRow][newCol]>obs+grid[newRow][newCol]){
                  cost[newRow][newCol]=obs+grid[newRow][newCol];
                  pq.add(new Pair(newRow,newCol,cost[newRow][newCol]));  
                }
               }
            }
        }
        return cost[n-1][m-1];
    }
}
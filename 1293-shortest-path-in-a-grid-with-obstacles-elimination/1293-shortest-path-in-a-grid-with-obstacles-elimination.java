class Pair{
    int row;
    int col;
    int obs ;
    int step ;
    Pair(int row ,int col,int obs,int step){
        this.row =row ;
        this.col=col;
        this.obs=obs;
        this.step=step;
    }
}
class Solution {
    public int shortestPath(int[][] grid, int k) {
     int n = grid.length;
     int m = grid[0].length;
     int [][]cost=new int[n][m];
     for(int []key :cost ){
        Arrays.fill(key,Integer.MAX_VALUE);
     }  
     cost[0][0]=grid[0][0];
     int []rowArray={-1,0,1,0};
     int []colArray={0,1,0,-1};
     PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
        return Integer.compare(a.step,b.step);
     });
     pq.add(new Pair(0,0,0,0));
     while(!pq.isEmpty()){
        Pair p=pq.remove();
        int  row = p.row ;
        int  col=p.col;
        int  obs = p.obs ;
        int step=p.step;
        if(row==n-1&&col==m-1){
            return step;
        }
        if(obs>cost[row][col]){
            continue;
        }
        for(int i =0;i<4;i++){
            int newRow = row+rowArray[i];
            int newCol = col+colArray[i];
            if(newRow>=0&&newRow<n&&newCol<m&&newCol>=0){
                int newObs = obs+grid[newRow][newCol];
                if(newObs<=k&&newObs<cost[newRow][newCol]){
                    cost[newRow][newCol]=newObs;
                    pq.add(new Pair(newRow,newCol,newObs,step+1));
                }
            }

        }
     }
     return -1;
    }
}
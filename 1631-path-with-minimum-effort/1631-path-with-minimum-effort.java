class Pair{
    int cost;
    int row ;
    int col;
    Pair(int cost ,int row ,int col){
        this.cost = cost ;
        this.row = row ;
        this.col= col;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
       int n = heights.length;
       int m = heights[0].length;
       int [][]st = new int[n][m]; 
       for(int []arr :st){
        Arrays.fill(arr,Integer.MAX_VALUE);

       }
       PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
        return Integer.compare(a.cost,b.cost);
       });
       st[0][0]=0;
       pq.add(new Pair(0,0,0));
       int []rowArray={0,-1,0,1};
       int []colArray={-1,0,1,0};
       while(!pq.isEmpty()){
        Pair p = pq.remove();
        int cost = p.cost;
        int row = p.row ;
        int col = p.col;
        if(st[row][col]<cost){
            continue;
        }
        if(row ==n-1&&col==m-1){
            return cost ;
        }
        for(int i =0;i<4;i++){
            int newRow = row+rowArray[i];
            int newCol = col+colArray[i];
            if(newRow>=0&&newRow<n&&newCol>=0&&newCol<m){
               int newCost=Math.max(Math.abs(heights[newRow][newCol]-heights[row][col]),cost);
               if(newCost<st[newRow][newCol]){
                st[newRow][newCol] = newCost;
                pq.add(new Pair(newCost, newRow, newCol));
               }
            }
        }
       }
       return 0;
    }
}
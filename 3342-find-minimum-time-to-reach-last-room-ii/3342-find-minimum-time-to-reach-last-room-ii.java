class Pair{
    int time ;
    int row ;
    int col;
    int count ;
    Pair(int time ,int row ,int col,int count){
        this.time =time ;
        this.row = row ;
        this.col=col;
        this.count =count ;
    }
}
class Solution {
    public int minTimeToReach(int[][] moveTime) {
      int n = moveTime.length;
      int m = moveTime[0].length;
      int []rowArray={-1,0,1,0};
      int []colArray={0,1,0,-1};
      int [][]cost = new int[n][m];
       for(int []key:cost){
       Arrays.fill(key,Integer.MAX_VALUE);
      }
      cost[0][0]=0;
      PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
        return Integer.compare(a.time,b.time);
      });
      pq.add(new Pair(0,0,0,1));
      while(!pq.isEmpty()){
        Pair p = pq.remove();
        int time = p.time ;
        int row = p.row ;
        int col = p.col;
        int count = p.count ;
        if(row==n-1&&col==m-1){
            return time;
        }
        for(int i =0;i<4;i++){
            int newRow = row+rowArray[i];
            int newCol = col+colArray[i];
            if(newRow>=0&&newRow<n&&newCol<m&&newCol>=0){
                int c = count%2==0?2:1;
                int newTime = Math.max(time ,moveTime[newRow][newCol])+c;
                if(newTime<cost[newRow][newCol]){
                    cost[newRow][newCol]=newTime;
                    pq.add(new Pair(newTime,newRow,newCol,count+1));
                }
            }
        }
      }
return  cost[n-1][m-1];
    }
}
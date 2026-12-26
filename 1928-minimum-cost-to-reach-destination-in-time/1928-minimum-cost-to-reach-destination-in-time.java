class Tuple{
    int node;
    int time;
    int cost;
    Tuple(int node ,int time ,int cost){
        this.node =node ;
        this.time =time ;
        this.cost=cost;
    }
}
class Pair{
    int node;
    int time;
    Pair(int node ,int time){
        this.node =node ;
        this.time =time ;
    }
}

class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
      int n = passingFees.length;
      ArrayList<ArrayList<Pair>> list= new ArrayList<>();
      for(int i =0;i<n;i++){
        ArrayList<Pair> ob=new ArrayList<>();
        list.add(ob);
      } 
      for(int i =0;i<edges.length;i++){
        list.get(edges[i][0]).add(new Pair(edges[i][1],edges[i][2]));
        list.get(edges[i][1]).add(new Pair(edges[i][0],edges[i][2]));
      } 
      int[][] costArray = new int[n][maxTime + 1];
      for (int i = 0; i < n; i++) {
        Arrays.fill(costArray[i], Integer.MAX_VALUE);
      }
      costArray[0][0]=passingFees[0];
      PriorityQueue<Tuple> pq = new PriorityQueue<>((a,b)->{
        return Integer.compare(a.cost,b.cost);
      });
      pq.add(new Tuple(0,0,passingFees[0]));
      while(!pq.isEmpty()){
         Tuple t = pq.remove();
         int node = t.node;
         int time =t.time;
         int cost =t.cost;
         if(cost>costArray[node][time]){
            continue;
         }
         if(node==n-1){
            return cost;
         }
         for(Pair p :list.get(node)){
            int newNode = p.node ;
            int newTime = p.time ;
            int newCost= passingFees[newNode] ;
            int totalTime = newTime+time ;
            if(totalTime<=maxTime&&newCost+cost<costArray[newNode][totalTime]){
                costArray[newNode][totalTime]=newCost+cost;
                pq.add(new Tuple(newNode ,totalTime,costArray[newNode][totalTime]));
            }
         }
      }
      return -1;
    }
}
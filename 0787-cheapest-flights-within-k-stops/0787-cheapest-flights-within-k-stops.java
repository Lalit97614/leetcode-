class Pair{
    int to;
    int cost;
    Pair(int to,int cost){
        this.to=to;
        this.cost=cost;
    }
}
class Triple{
    int stops;
    int node ;
    int cost;
    Triple(int stops ,int node ,int cost){
        this.stops = stops ;
        this.node =node ;
        this.cost=cost;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>> list = new ArrayList<>();
        for(int i =0;i<=n;i++){
            List<Pair> ob = new ArrayList<>();
            list.add(ob);
        }
        for(int i =0;i<flights.length;i++){
            list.get(flights[i][0]).add(new Pair(flights[i][1],flights[i][2]));
        }
        int []costArray= new int[n+1];
        Arrays.fill(costArray,Integer.MAX_VALUE);
        costArray[src]=0;
        Queue<Triple> q = new LinkedList<>();
        q.add(new Triple(0,src,0));
        while(!q.isEmpty()){
            Triple t = q.poll();
            int stops = t.stops ;
            int node = t.node;
            int cost = t.cost ;
            for(Pair p :list.get(node)){
                int newCost = p.cost;
                if(newCost+cost<costArray[p.to]&&stops<=k){
                    costArray[p.to]=newCost+cost;
                    q.add(new Triple(stops+1,p.to,newCost+cost));
                }
            }
        }
        return costArray[dst]==Integer.MAX_VALUE?-1:costArray[dst];
    }
}
class Pair{
    Point p;
    int distance ;
    Pair(Point p,int distance){
       this.p=p;
        this.distance = distance ;
    }
}
class Point{
    int x;
    int y ;
    int index ;
    Point(int x,int y ,int index){
        this.x=x ;
        this.y =y;
        this.index =index ;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean vis[]=new boolean[n];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(a.distance ,b.distance);
        });
        int cost =0;
        int j=0;
        pq.add(new Pair(new Point(points[0][0],points[0][1],0),0));
        while(!pq.isEmpty()&&j<n){
          Pair p =pq.poll();
          Point t = p.p;
          int ind = t.index ;
          if(vis[ind]) continue ;
           vis[ind] = true;
           cost += p.distance;
            j++;
          for(int i =0;i<n;i++){
            if(!vis[i]){
                   int distance=Math.abs(t.x - points[i][0])+ Math.abs(t.y - points[i][1]);
                    Point next = new Point(
                        points[i][0], points[i][1], i
                    );

                    pq.add(new Pair(next, distance));
            }
          }
        }
      return cost;
    }
}
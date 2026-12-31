class Solution {
    public long maximumImportance(int n, int[][] roads) {
       ArrayList<ArrayList<Integer>> list=new ArrayList<>();
       for(int i=0;i<n;i++){
           ArrayList<Integer> ob = new ArrayList<>();
           list.add(ob);
       } 
       for(int i=0;i<roads.length;i++){
        list.get(roads[i][0]).add(roads[i][1]);
        list.get(roads[i][1]).add(roads[i][0]);
       }
       int []fre = new int[n];
        for(int i =0;i<n;i++){
           fre[i]=list.get(i).size();
       }
       Arrays.sort(fre);
       long sum =0;
       int t=1;
       for(int i =0;i<n;i++){
         sum+=((long)fre[i]*t);
         t++;
       }
       return sum;
    }
}
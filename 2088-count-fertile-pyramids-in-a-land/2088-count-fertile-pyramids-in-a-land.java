class Solution {
    public void reverseGrid(int [][]grid){
        int n = grid.length;
        int m = grid[0].length;
        int mid =n/2;
        for(int i =0;i<mid;i++){
            for(int j=0;j<m;j++){
                int temp=grid[i][j];
                grid[i][j]=grid[n-1-i][j];
                grid[n-1-i][j]=temp;
            }
        }
        
    }
    public int countGrid(int [][]grid){
        int n = grid.length;
        int m = grid[0].length;
        int res=0;
        for(int i=1;i<n;i++){
          for(int j=1;j<m-1;j++){
           if(grid[i][j]!=0 && grid[i-1][j]!=0 && grid[i-1][j-1]!=0 && grid[i-1][j+1]!=0){
               grid[i][j]=Math.min(grid[i-1][j-1],grid[i-1][j+1])+1;
            }
           if(grid[i][j] != 0) {
             res += grid[i][j] - 1;
            }
          }
       } 
       return res;
    }
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] copy = new int[n][m];
        for(int i = 0; i < n; i++){
          copy[i] = grid[i].clone();
     }
    int result =0;
    result+= countGrid(copy)   ; 
    reverseGrid(grid);
    result+=countGrid(grid);
    return result;
    }
}
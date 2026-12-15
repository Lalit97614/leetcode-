class Solution {
    public int countS(int [][]matrix){
        int n= matrix.length;
        int m = matrix[0].length;
        int res=0;
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]!=0&&i>0&&j>0&&matrix[i][j-1]!=0&&matrix[i-1][j]!=0&&matrix[i-1][j-1]!=0){
                   matrix[i][j]=Math.min(matrix[i][j-1],Math.min(matrix[i-1][j],matrix[i-1][j-1]))+1 ;
                }
                if(matrix[i][j]!=0){
                    res+=matrix[i][j];
                }
            }
        }
        return res;
    }
    public int countSquares(int[][] matrix) {
       return countS(matrix) ;
    }
}
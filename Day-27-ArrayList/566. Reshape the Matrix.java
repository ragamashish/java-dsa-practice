class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int[][] newmat=new int[r][c];
        int index=0;
        int m=mat.length;
        int n=mat[0].length;
        if((m*n)!=(r*c))
        return mat;
        else{
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    int newRow=index/c;
                    int newCol=index%c;
                    newmat[newRow][newCol]=mat[i][j];
                    index++;
                }
            }
        }
        return newmat;
    }
}

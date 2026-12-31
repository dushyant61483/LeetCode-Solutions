class Solution {
    public void setZeroes(int[][] matrix) {
        List<int[]> zeroes = new ArrayList<>();
        int n = matrix.length;
        int m = matrix[0].length;

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(matrix[i][j] == 0){
                    zeroes.add(new int[]{i,j});
                }
            }
        }
        int size = zeroes.size();
        for(int i = 0 ; i < size ; i++){
            int row = zeroes.get(i)[0];
            int col = zeroes.get(i)[1];
            for(int j = 0 ; j< m ; j++){
                matrix[row][j] = 0;
            }
            for(int k = 0 ; k < n; k++){
                matrix[k][col] = 0;
            }
        }
    }
}
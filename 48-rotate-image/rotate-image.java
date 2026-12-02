class Solution {
    public void rotate(int[][] matrix) {
        ArrayList<ArrayList<Integer>>temp = new ArrayList<>();
        int n = matrix.length;

        for(int i = 0; i < n; i++) {
            temp.add(new ArrayList<>());
        }
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                temp.get(i).add(j, matrix[n-1-j][i]);
            }
        }

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                matrix[i][j] = temp.get(i).get(j);
            }
        }
    }
}
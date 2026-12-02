class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer>ans = new ArrayList<>();
        int srow = 0, erow = matrix.length-1, scol = 0, ecol = matrix[0].length-1;

        while(srow <= erow && scol <= ecol){
            //top
            for(int i = scol; i<=ecol; i++){
                ans.add(matrix[srow][i]);
            }

            //right
            for(int i = srow+1; i<=erow; i++){
                ans.add(matrix[i][ecol]);
            }

            //bottom
            if(srow!=erow){
                for(int i = ecol-1; i>=scol; i--){
                   ans.add(matrix[erow][i]);
                }
            }

            //left
            if(scol!=ecol){
                for(int i = erow-1; i>=srow+1; i--){
                   ans.add(matrix[i][scol]);
                }
            }

            srow++;
            erow--;
            scol++;
            ecol--;
        } 

        return ans;
    }
}
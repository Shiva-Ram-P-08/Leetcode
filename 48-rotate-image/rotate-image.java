class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i = 0; i < n; i++)
        {
            for(int j = i + 1; j < n; j++)
            {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        int i = 0, j = n - 1;
        while(i < j)
        {
            int idx = 0;
            while(idx < n)
            {
                int temp = matrix[idx][i];
                matrix[idx][i] = matrix[idx][j];
                matrix[idx][j] = temp;
                idx++;
            }
            i++;
            j--;
        }
    }
}
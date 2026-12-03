class Solution {
    public int[][] generateMatrix(int n) {
        int arr[][] = new int[n][n];
        int count = 0;
        int val = 1;
        int left = 0, right = n - 1, top = 0, bottom = n - 1;
        while(count < n * n)
        {
            for(int i = left; i <= right && count < n * n; i++)
            {
                arr[top][i] = val;
                val++;
                count++;
            }
            top++;
            for(int i = top; i <= bottom && count < n * n; i++)
            {
                arr[i][right] = val;
                val++;
                count++;
            }
            right--;
            for(int i = right; i >= left && count < n * n; i--)
            {
                arr[bottom][i] = val;
                val++;
                count++;
            }
            bottom--;
            for(int i = bottom; i >= top && count < n * n; i--)
            {
                arr[i][left] = val;
                val++;
                count++;
            }
            left++;
        }
        return arr;
    }
}
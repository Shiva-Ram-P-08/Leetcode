class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n = matrix.length * matrix[0].length;
        List<Integer> list = new ArrayList<>();
        int left = 0, right = matrix[0].length - 1, top = 0, bottom = matrix.length - 1;
        int count = 0;
        while(count < n)
        {
            for(int i = left; i <= right && count < n; i++)
            {
                list.add(matrix[top][i]);
                count++;
            }
            top++;
            for(int i = top; i <= bottom && count < n; i++)
            {
                list.add(matrix[i][right]);
                count++;
            }
            right--;
            for(int i = right; i >= left && count < n; i--)
            {
                list.add(matrix[bottom][i]);
                count++;
            }
            bottom--;
            for(int i = bottom; i >= top && count < n; i--)
            {
                list.add(matrix[i][left]);
                count++;
            }
            left++;
        }
        return list;
    }
}
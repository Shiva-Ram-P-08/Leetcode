class Solution {
    public boolean exist(char[][] board, String word) {
        boolean visited[][] = new boolean[board.length][board[0].length];
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < board.length; i++)
        {
            for(int j = 0; j < board[0].length; j++)
            {
                if(func(i, j, board, word, sb, visited))
                    return true;
            }
        }
        return false;
    }
    public static boolean func(int i, int j, char board[][], String word, StringBuilder sb, boolean visited[][])
    {
        if(sb.toString().equals(word))
            return true;
        if(i < 0 || j < 0 || i == board.length || j == board[0].length || visited[i][j] || (sb.length() > 0 && sb.charAt(sb.length() - 1) != word.charAt(sb.length() - 1)))
        {
            return false;
        }
        visited[i][j] = true;
        sb.append(board[i][j]);
        if(func(i + 1, j, board, word, sb, visited) || func(i, j + 1, board, word, sb, visited) || func(i, j - 1, board, word, sb, visited) || func(i - 1, j, board, word, sb, visited))
            return true;
        sb.deleteCharAt(sb.length() - 1);
        visited[i][j] = false;
        return false;
    }
}
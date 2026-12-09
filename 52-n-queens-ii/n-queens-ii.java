class Solution {
    public int totalNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        char board[][] = new char[n][n];
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                board[i][j] = '.';
            }
        }
        func(0, n, res, list, board);
        return res.size();
    }
    public static void func(int idx, int n, List<List<String>> res, List<List<Integer>> list, char board[][])
    {
        if(idx == n)
        {
            List<String> l = new ArrayList<>();
            for(int i = 0; i < n; i++)
            {
                String str = new String(board[i]);
                l.add(str);
            }
            res.add(new ArrayList<>(l));
            return;
        }
        for(int i = 0; i < n; i++)
        {
            if(check(idx, i, n, board, list))
            {
                list.add(new ArrayList<>(Arrays.asList(idx, i)));
                board[idx][i] = 'Q';
                func(idx + 1, n, res, list, board);
                board[idx][i] = '.';
                list.remove(list.size() - 1);
            }
        }
    }
    public static boolean check(int i, int j, int n, char board[][], List<List<Integer>> l)
    {
        for(int k = 0; k < l.size(); k++)
        {
            int r = l.get(k).get(0), c = l.get(k).get(1);
            if(r == i || c == j)
                return false;
        }
        // Upper-left diagonal
        int r = i - 1;
        int c = j - 1;
        while (r >= 0 && c >= 0) 
        {
            ArrayList<Integer> l1 = new ArrayList<>();
            l1.add(r);
            l1.add(c);
            if(l.contains(l1))
                return false;
            r--;
            c--;
        }

        // Upper-right diagonal
        r = i - 1;
        c = j + 1;
        while (r >= 0 && c < board[0].length) 
        {
            ArrayList<Integer> l1 = new ArrayList<>();
            l1.add(r);
            l1.add(c);
            if(l.contains(l1))
                return false;
            r--;
            c++;
        }
        return true;
    }
}
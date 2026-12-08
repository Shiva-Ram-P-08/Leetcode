class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++)
        {
            arr[i] = i + 1;
        }
        func(0, arr, res, list, k, n);
        return res;
    }
    public static void func(int idx, int arr[], List<List<Integer>> res, ArrayList<Integer> list, int k, int n)
    {
        if(list.size() == k)
        {
            res.add(new ArrayList<>(list));
            return;
        }
        if(idx == n)
        {
            return;
        }
        for(int i = idx; i < n; i++)
        {
            list.add(arr[i]);
            func(i + 1, arr, res, list, k, n);
            list.remove(list.size() - 1);
        }
    }
}
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        boolean visit[] = new boolean[arr.length];
        func(0, 0, arr, visit, res, list, k, n);
        return res;
    }
    public static void func(int idx, int sum, int arr[], boolean visit[], List<List<Integer>> res, List<Integer> list, int k, int n)
    {
        if(list.size() == k && sum == n)
        {
            res.add(new ArrayList<>(list));
            return;
        }
        else if(idx == arr.length || visit[idx] || sum > n || list.size() > k)
        {
            return;
        }
        visit[idx] = true;
        list.add(arr[idx]);
        sum += arr[idx];
        func(idx + 1, sum, arr, visit, res, list, k, n);
        list.remove(list.size() - 1);
        sum -= arr[idx];
        func(idx + 1, sum, arr, visit, res, list, k, n);
        visit[idx] = false;
    }
}
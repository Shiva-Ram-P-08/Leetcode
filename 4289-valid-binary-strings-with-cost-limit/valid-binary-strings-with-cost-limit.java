class Solution {
    public List<String> generateValidStrings(int n, int k) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int arr[] = new int[]{0, 1};
        func(0, arr, n, k, res, sb);
        return res;
    }
    public static void func(int val, int arr[], int n, int k, List<String> res, StringBuilder sb)
    {
        if(val > k || (sb.length() >= 2 && (sb.charAt(sb.length() - 1) == '1' && sb.charAt(sb.length() - 2) == '1')))
        {
            return;
        }
        if(sb.length() == n && val <= k)
        {
            res.add(sb.toString());
            return;
        }
        for(int i = 0; i < arr.length; i++)
        {
            int curr = 0;
            if(arr[i] == 1)
                curr = sb.length();
            sb.append(String.valueOf(arr[i]));
            func(val + curr, arr, n, k, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
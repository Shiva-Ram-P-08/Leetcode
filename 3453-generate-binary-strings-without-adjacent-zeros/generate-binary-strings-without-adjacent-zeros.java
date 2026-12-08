class Solution {
    public List<String> validStrings(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        String arr[] = new String[]{"0", "1"};
        func(arr, n, res, sb);
        return res;
    }
    public static void func(String arr[], int n, List<String> res, StringBuilder sb)
    {
        if(sb.length() >= 2 && sb.charAt(sb.length() - 1) == '0' && sb.charAt(sb.length() - 2) == '0')
        {
            return;
        }
        if(sb.length() == n)
        {
            res.add(sb.toString());
            return;
        }
        for(int i = 0; i < arr.length; i++)
        {
            sb.append(arr[i]);
            func(arr, n, res, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
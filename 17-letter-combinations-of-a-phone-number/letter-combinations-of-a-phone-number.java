class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, String> map = new HashMap<>();
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");
        func(0, digits, res, sb, map);
        return res;
    }
    public static void func(int idx, String digits, List<String> res, StringBuilder sb, HashMap<Integer, String> map)
    {
        if(sb.length() == digits.length())
        {
            res.add(sb.toString());
            return;
        }
        
        int val = Character.getNumericValue(digits.charAt(idx));
        String str = map.get(val);
        for(int j = 0; j < str.length(); j++)
        {
            sb.append(str.charAt(j));
            func(idx + 1, digits, res, sb, map);
            sb.deleteCharAt(sb.length() - 1);
        }
        
    }
}
class Solution {
    public String decryptMessage(String s) {
        StringBuilder res = new StringBuilder();
        String arr[] = s.split(" ");
        for(int i = 0; i < arr.length; i++)
        {
            StringBuilder sb = new StringBuilder();
            String part[] = arr[i].split("#");
            int val = Integer.parseInt(part[1]) % 26;
            for(int j = 0; j < part[0].length(); j++)
            {
                char ch = part[0].charAt(j);
                sb.append((char)('a' + (ch - 'a' - val + 26) % 26));
            }
            res.append(sb.toString());
            res.append(" ");
        }
        return res.toString().trim();
    }
}
class Solution {
    public String countAndSay(int n) {
        String str = "1";
        for(int i = 2; i <= n; i++)
        {
            String temp = str;
            StringBuilder sb = new StringBuilder();
            int count = 1;
            char prev = temp.charAt(0);
            for(int j = 1; j < temp.length(); j++)
            {
                char ch = temp.charAt(j);
                if(ch == prev)
                {
                    count++;
                }
                else
                {
                    sb.append(String.valueOf(count));
                    sb.append(prev);
                    prev = ch;
                    count = 1;
                }
            }
            sb.append(String.valueOf(count));
            sb.append(prev);
            str = sb.toString();
        }
        return str;
    }
}
class Solution {
    public int compress(char[] chars) {
        StringBuilder sb = new StringBuilder();
        char prev = chars[0];
        int count = 1;
        for(int i = 1; i < chars.length; i++)
        {
            char ch = chars[i];
            if(ch == prev)
            {
                count++;
            }
            else
            {
                sb.append(prev);
                if(count > 1) // Because of 2nd given test case
                    sb.append(String.valueOf(count));
                count = 1;
                prev = ch;
            }
        }
        sb.append(prev);
        if(count > 1) // Because of 2nd given test case
            sb.append(String.valueOf(count));
        for(int i = 0; i < sb.length(); i++)
        {
            chars[i] = sb.charAt(i);
        }
        return sb.length();
    }
}
class Solution {
    public String compressedString(String word) {
        StringBuilder sb = new StringBuilder();
        char prev = word.charAt(0);
        int count = 1;
        for(int i = 1; i < word.length(); i++)
        {
            char ch = word.charAt(i);
            if(ch == prev)
            {
                count++;
                if(count == 9)
                {
                    sb.append(count);
                    sb.append(prev);
                    count = 0;
                }
            }
            else
            {
                if(count >= 1)
                {
                    sb.append(count);
                    sb.append(prev);
                }
                count = 1;
                prev = ch;
            }
        }   
        if(count >= 1)
        {
            sb.append(count);
            sb.append(prev);
        }
        return sb.toString();
    }
}
class Solution {
    public String decryptMessage(String s) {
        StringBuilder res = new StringBuilder();
        StringBuilder num = new StringBuilder();
        boolean check = false;
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            if(check)
            {
                num.append(ch);
                if(i + 1 < s.length())
                {
                    char ch1 = s.charAt(i + 1);
                    if(ch1 == ' ' || (ch1 >= 'a' && ch1 <= 'z'))
                    {
                        int j = res.length() - 1;
                        int val = (Integer.parseInt(String.valueOf(num))) % 26;
                        while(j >= 0 && res.charAt(j) != ' ')
                        {
                            char ch2 = res.charAt(j);
                            char ch3 = (char)('a' + (ch2 - 'a' - val + 26) % 26);
                            res.setCharAt(j, ch3);
                            j--;
                        }
                        num.setLength(0);
                        check = false;
                    }
                }
            }
            else if(ch == '#')
                check = true;
            else if(ch == ' ' || (ch >= 'a' && ch <= 'z'))
                res.append(ch);
            
        }
        int j = res.length() - 1;
        int val = (Integer.parseInt(String.valueOf(num))) % 26;
        while(j >= 0 && res.charAt(j) != ' ')
        {
            char ch2 = res.charAt(j);
            char ch3 = (char)('a' + (ch2 - 'a' - val + 26) % 26);
            res.setCharAt(j, ch3);
            j--;
        }
        return res.toString();
    }
}
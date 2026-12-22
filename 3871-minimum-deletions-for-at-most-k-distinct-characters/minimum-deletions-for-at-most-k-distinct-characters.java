class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int freq_count = 0;
        for(char ch : s.toCharArray())
        {
            freq[ch - 'a']++;
            if(freq[ch - 'a'] == 1)
                freq_count++;
        }
        if(freq_count <= k)
            return 0;
        int del_count = 0;
        Arrays.sort(freq);
        for(int i = 0; i < freq.length; i++)
        {
            if(freq[i] == 0)
                continue;
            else
            {
                while(freq[i] != 0)
                {
                    del_count++;
                    freq[i]--;
                }
                freq_count--;
                if(freq_count == k)
                    return del_count;
            }
        }
        return 0;
    }
}
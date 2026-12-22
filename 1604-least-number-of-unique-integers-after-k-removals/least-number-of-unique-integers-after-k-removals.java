class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int val : arr)
        {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        int freq_count = map.size();
        int freq[] = new int[map.size()];
        int idx = 0;
        for(int val : map.values())
        {
            freq[idx] = val;
            idx++;
        }
        Arrays.sort(freq);
        for(int i = 0; i < arr.length && k > 0; i++)
        {
            if(freq[i] == 0)
                continue;
            while(freq[i] != 0 && k > 0)
            {
                freq[i]--;
                k--;
            }
            if(freq[i] == 0)
                freq_count--;
        }
        return freq_count;
    }
}
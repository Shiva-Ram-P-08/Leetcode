class Solution {
    public int[] findXSum(int[] nums, int k, int x) {
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++)
        {
            if(i + k > nums.length)
                break;
            HashMap<Integer, Integer> map = new HashMap<>();
            for(int j = i; j < i + k; j++)
            {
                map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            }
            List<Map.Entry<Integer, Integer>> l = new ArrayList<>(map.entrySet());
            l.sort((a, b) -> {
                if(!a.getValue().equals(b.getValue()))
                    return b.getValue() - a.getValue();
                return b.getKey() - a.getKey();
            });
            int temp = Math.min(x, l.size());
            int sum = 0;
            int idx = 0;
            while(temp-- > 0)
            {
                sum += (l.get(idx).getKey() * l.get(idx).getValue());
                idx++;
            }
            list.add(sum);
        }
        int arr[] = new int[list.size()];
        for(int i = 0; i < list.size(); i++)
        {
            arr[i] = list.get(i);
        }
        return arr;
    }
}
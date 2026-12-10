class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            map.put(nums[i], i);
        }
        for(int i = 0; i < operations.length; i++)
        {
            int a = operations[i][0], b = operations[i][1];
            if(map.containsKey(a))
            {
                int idx = map.get(a);
                map.remove(a);
                map.put(b, idx);
                nums[idx] = b;
            }
            
        }
        return nums;
    }
}
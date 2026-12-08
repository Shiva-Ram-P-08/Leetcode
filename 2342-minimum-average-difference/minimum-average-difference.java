class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum1 = 0;
        long sum2 = 0;
        for(int a : nums)
        {
            sum2 += a;
        }
        int n = nums.length;
        int idx = -1;
        long min = Long.MAX_VALUE;
        for(int i = 0; i < n; i++)
        {
            long val = nums[i];
            sum1 += val;
            sum2 -= val;
            long avg1 = sum1 / (i + 1);
            long avg2 = (i == n - 1) ? 0 : sum2 / (n - (i + 1));
            long diff = Math.abs(avg1 - avg2);
            if(diff < min)
            {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}
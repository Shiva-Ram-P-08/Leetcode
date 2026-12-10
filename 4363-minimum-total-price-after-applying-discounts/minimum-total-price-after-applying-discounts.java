class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        double sum = 0.00000;
        Arrays.sort(prices);
        Arrays.sort(discounts);
        int i = prices.length - 1;
        int j = discounts.length - 1;
        while(i >= 0 && j >= 0)
        {
            int val = prices[i], dis = discounts[j];
            sum += ((double)(val * (100 - dis)) / 100);
            i--;
            j--;
        }
        while(i >= 0)
        {
            int val = prices[i];
            sum += val;
            i--;
        }
        return sum;
    }
}
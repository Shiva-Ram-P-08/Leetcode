class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int count = 0, rem = 0;
        while(numBottles + rem >= numExchange)
        {
            count += numBottles;
            int total = numBottles + rem;
            numBottles = (total / numExchange);
            rem = (total % numExchange);
        }
        return count + numBottles;
    }
}
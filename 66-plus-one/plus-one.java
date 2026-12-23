import java.math.*;
class Solution {
    public int[] plusOne(int[] digits) {
        StringBuilder sb = new StringBuilder();
        for(int a : digits)
        {
            sb.append(String.valueOf(a));
        }
        BigInteger val = new BigInteger(sb.toString());
        BigInteger res = val.add(BigInteger.ONE);
        String str = res.toString();
        int arr[] = new int[str.length()];
        int idx = 0;
        for(char ch : str.toCharArray())
        {
            arr[idx++] = Character.getNumericValue(ch);
        }
        return arr;
    }
}
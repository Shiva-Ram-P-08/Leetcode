class Solution {
    public int passThePillow(int n, int time) {
        int res = 1;
        boolean front = true;
        while(time-- > 0)
        {
            if(front)
            {
                res++;
            }
            else
            {
                res--;
            }
            if(res == n || res == 1)
            {
                if(front)
                    front = false;
                else
                    front = true;
            }
        }
        return res;
    }
}
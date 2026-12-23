class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1){
            return Integer.MAX_VALUE;
        }

        boolean negative = (dividend<0)!=(divisor<0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        long count = 0;

        while(a>=b){
            long chunk = b;
            long times = 1;
            while(chunk+chunk<=a){
                chunk += chunk;
                times += times;
            }
            a -= chunk;
            count += times;
        }
        return (int) (negative? -count : count);
    }
}
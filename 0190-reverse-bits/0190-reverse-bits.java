class Solution {
    public int reverseBits(int n) {
        int size = 32;
        int[] bit = new int[size];
        for(int i =0;i<size;i++){
            bit[i] = n&1;
            n>>>=1;
        }
        int result = 0;
        for(int i= 0; i<size; i++){
            result = (result<<1)|bit[i];
        }
        return result;
    }
}
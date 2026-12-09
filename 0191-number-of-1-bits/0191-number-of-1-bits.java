class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while(n!=0){
            count += n&1; //맨 끝 비트가 1이면 +1;
            n >>>= 1; //오른쪽으로 한 칸 밀기
        }
        return count;                      
    }
}
/*
a,b 를 비트로 바꿔.
근데 이거 잠시만 . 부호는 어떻게 해야하지? 부호문제가 좀 있었네 ㅎ ㅓ허 



*/

class Solution {
    public int getSum(int a, int b){
        while(b!=0){
            int carry = (a&b) <<1;
            a = a^b;
            b = carry;
        }
        return a;
    }
}
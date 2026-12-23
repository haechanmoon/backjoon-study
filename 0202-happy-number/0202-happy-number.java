class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        while(!set.contains(n)){
            set.add(n);
            n = getNextInt(n);
            if(n==1){
                return true;
            }
        }
        return false;
    }

    private int getNextInt(int n){
        int sum = 0;
        while(n>0){
            int a = n%10;
            sum += a*a;
            n/=10;
        }
        return sum;
    }
}
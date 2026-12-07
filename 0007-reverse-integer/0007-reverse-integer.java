class Solution {
    public int reverse(int x) {
        /*
        while(x%10==0){
            x/=10;
        }

        char[] makeChar = Integer.toString(x).toCharArray();
        int n = makeChar.length;
        int left = 0;
        int right = n-1;
        if(makeChar[left]=='-'){
            left++;
        }
        while(left<right){
            char temp = makeChar[left];
            makeChar[left] = makeChar[right];
            makeChar[right] = temp;
            left++;
            right--;
        }
        int result = 0;
        for(int i = n-1;i>=0;i--){
            if(makeChar[i]=='-'){
                result *= -1;
                break;
            }
            result += Character.parseInt(makeChar[i])*Math.pow(10,n-1-i);
        }
        return result;
    }
    */
    int result = 0;
    while(x!=0){
        int digit = x%10;
        x/=10;

        if(result>Integer.MAX_VALUE/10||result<Integer.MIN_VALUE/10){
            return 0;
        }
        result = result * 10 + digit;
    }
    return result;



    }
}
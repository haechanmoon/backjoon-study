class Solution {
    public int romanToInt(String s) {
        int result = 0;
        char[] arr = s.toCharArray();
        for(int i = 0 ;i<arr.length;i++){
            if(i<arr.length-1&&arr[i]=='I'&&arr[i+1]=='V'){
                result += 4;
                i++;
            } else if(i<arr.length-1&&arr[i]=='I'&&arr[i+1]=='X'){
                result += 9;
                i++;
            } else if(i<arr.length-1&&arr[i]=='X'&&arr[i+1]=='L'){
                result += 40;
                i++;
            } else if(i<arr.length-1&&arr[i]=='X'&&arr[i+1]=='C'){
                result += 90;
                i++;
            } else if(i<arr.length-1&&arr[i]=='C'&&arr[i+1]=='D'){
                result += 400;
                i++;
            } else if(i<arr.length-1&&arr[i]=='C'&&arr[i+1]=='M'){
                result += 900;
                i++;
            } else if(arr[i] == 'M') {
                result += 1000;
            } else if(arr[i] == 'D') {
                result += 500;
            } else if(arr[i] == 'C') {
                result += 100;
            } else if(arr[i] == 'L'){
                result += 50;
            } else if(arr[i] == 'X'){
                result += 10;
            } else if(arr[i] == 'V'){
                result += 5;
            } else if(arr[i] == 'I'){
                result += 1;
            }
        }
        return result;
    }
}
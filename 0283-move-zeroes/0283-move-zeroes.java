/*
left = 0;
right = length-1;
*/

class Solution {
    public void moveZeroes(int[] nums) {
        int slot = 0;
        for(int i = 0 ; i<nums.length;i++){
            if(nums[i]!=0){
                int temp = nums[slot];
                nums[slot] = nums[i];
                nums[i] = temp;
                slot++;
            }
        }
    }
}
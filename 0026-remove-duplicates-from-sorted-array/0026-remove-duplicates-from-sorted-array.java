class Solution {
    public int removeDuplicates(int[] nums) {
        int insertPosition = 1;
        int currentNumber = nums[0];
        for(int i = 0 ;i<nums.length;i++){
            if(nums[i]!=currentNumber){
                currentNumber = nums[i];
                nums[insertPosition] = currentNumber;
                insertPosition++;
            }
        }
        return insertPosition;
    }
}
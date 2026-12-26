class Solution {
    public int removeDuplicates(int[] nums) {
        int firstMeet = 0;

        for(int i = 0 ;i<nums.length;i++){
            if(nums[firstMeet] != nums[i]){
                firstMeet++;
                nums[firstMeet] = nums[i];
            }
        }
        return firstMeet+1;
    }
}
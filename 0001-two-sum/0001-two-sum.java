class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int[] result = new int[2];
        for(int i = 0 ;i<nums.length-1;i++){
            int start = nums[i];
            for(int j = i+1;j<nums.length;j++){
                int end = nums[j];
                if(target-start==end){
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }
}
class Solution {
    public void moveZeroes(int[] nums) {
        int b = nums.length-1;
        if(nums.length==1){
            System.out.print(nums);
            return;
        }
        for(int i = nums.length-1 ; i>=0;i--){
            if(nums[i]==0){
                int a = i;
                while(nums[b]!=0){
                    int temp = nums[a+1];
                    nums[a+1] = nums[a];
                    nums[a] = temp;
                    a++;
                }
                b--;
            }
             else{
                continue;
            }
        }
        System.out.print(nums);
    }
}
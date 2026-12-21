class Solution {

/*
0-> red
1-> white
2-> blue

two pointer
fixed = 0, moved =1
find all zero first;
for([0,2])
while(nums.length){
    if(nums[moved]==i)
        switch with nums[fixed];
    fixed++;
    moved++;
}
*/
/*    
    public void sortColors(int[] nums) { //red,white,blue
        int fixed = 0;
        int moved = 0;
        for(int i =0 ;i<2;i++){
            while(moved<=nums.length-1){
                if(nums[moved]==i){
                    int temp = nums[moved];
                    nums[moved] = nums[fixed];
                    nums[fixed] = temp;
                    fixed++;
                }
                moved++;
            }
            moved = fixed;
        }
    }
*/
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length-1;

        while(mid<=high){
            if(nums[mid]==0){
                swap(nums,low,mid);
                low++;
                mid++;
            } else if(nums[mid]==1){
                mid++;
            } else {
                swap(nums,mid,high);
                high--;
            }
        }
        
    }

    private void swap(int[] nums, int start, int end){
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }
}
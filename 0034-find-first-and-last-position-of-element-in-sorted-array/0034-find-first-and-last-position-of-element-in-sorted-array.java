class Solution {

    private int[] nums;
    private int target;

    public int[] searchRange(int[] nums, int target) {
        this.nums = nums;
        this.target = target;
        int first = findFirst();
        int last = findLast();
        return new int[] {first, last};
    }

    private int findFirst(){
        int first = 0;
        int last = nums.length-1;
        int answer = -1;

        while(first<=last){
            int mid = first + (last-first)/2;
            if(nums[mid]<target){
                first = mid+1;
            } else if(nums[mid]>target){
                last = mid-1;
            } else{
                answer = mid;
                last = mid-1;
            }
        }
        return answer;
    }

    private int findLast(){
        int first = 0;
        int last = nums.length-1;
        int answer = -1;

        while(first<=last){
            int mid = first + (last-first)/2;
            if(nums[mid]<target){
                first = mid+1;
            } else if(nums[mid]>target){
                last = mid-1;
            } else{
                answer = mid;
                first = mid+1;
            }
        }
        return answer;
    }
}
/*
left랑 right를 정하고 중간값으로 mid+1을 비교한다.
while(left<right)
    mid = left+(right-left)/2;
    만약 미드가 미드 다음꺼보다 크다면. 그게 peak가 될 확률이 크다. 
    근데 그 미드가 이제 맨끝은 아니여야한다.
    left가 
    nums가 


*/
class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length-1;

        while(left<right){
            int mid = left + (right - left)/2;
            if(nums[mid]> nums[mid+1]){
                right = mid;
            } else{
                left= mid+1;
            }
        }
        return left;
    }
}
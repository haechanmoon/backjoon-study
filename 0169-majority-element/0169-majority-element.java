class Solution {
    public int majorityElement(int[] nums) {
        /*Okay. so this is important that what is majorityElement is.
        So. I understand what it is.
        It's the number that over n/2.
        let's check Constraints.
        nums[i] range not over Integer.
        So I can use int.
        I will use Map!
        it'ii be useful what number is over than half.
        but theres
        */
        int candidate =0;
        int vote =0;
        for(int i =0; i<nums.length;i++){
            if(vote==0){
                candidate = nums[i];
                vote++;
            } else{
                if(candidate!=nums[i]){
                    vote--;
                } else{
                    vote++;
                }
            }
        }
        return candidate;
    }
}
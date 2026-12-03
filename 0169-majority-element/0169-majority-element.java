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
        
        */

        Map<Integer, Integer> count = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
            if (count.get(num) > n / 2) {
                return num;
            }
        }
        return -1;
    }
}
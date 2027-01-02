/*
3pointer
 1. num11[m-1];
 2. nums2[n-1];
 3. nums1[m+n-1];
*/


class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int n1 = m-1;
        int n2 = n-1;
        int n3 = m+n-1;
        while(n2>=0){
            if(n1>=0&&nums1[n1]>nums2[n2]){
                nums1[n3] = nums1[n1];
                n1--;
            } else{
                nums1[n3] = nums2[n2];
                n2--;
            }
            n3--;
        }
    }
}
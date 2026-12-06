import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int value : nums1){
            map.put(value, map.getOrDefault(value, 0)+1);
        }
        List<Integer> list = new ArrayList<>();
        for(int num : nums2){
            if(map.getOrDefault(num,0)>0){
                list.add(num);
                map.put(num, map.get(num)-1);
            }
        }
        int[] arr = new int[list.size()];
        for(int i = 0 ;i<list.size();i++){
            arr[i] = list.get(i);
        }
        return arr;
    }
}
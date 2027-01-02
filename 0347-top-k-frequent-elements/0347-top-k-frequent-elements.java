class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(map.get(a), map.get(b))
        );

        for(int v : map.keySet()){
            pq.offer(v);

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] result = new int[k];
        for(int i =0 ;i<k;i++){
            result[i] = pq.poll();
        }
        return result;
    }
}
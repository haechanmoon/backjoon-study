class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        List<int[]> results = new ArrayList<>();

        for(int i =0;i<intervals.length;i++){
            int[] cur = intervals[i];

            if(results.isEmpty()){
                results.add(cur);
                continue;
            }

            int[] last = results.get(results.size()-1);
            if(last[1]<cur[0]){
                results.add(cur);
            } else{
                last[1] = Math.max(last[1],cur[1]);
            }
        }

        return results.toArray(new int[0][]);
    }
}
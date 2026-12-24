class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for(char c : tasks){
            counts[c-'A']++;
        }

        int maxCount = 0;
        int maxCountTasks = 0;
        for(int count : counts){
            if(count > maxCount){
                maxCount = count;
                maxCountTasks = 1;
            }else if(count==maxCount){
                maxCountTasks++;
            }
        }
        return Math.max(tasks.length, (maxCount-1) * (n+1) + maxCountTasks);
    }
}
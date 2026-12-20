class Solution {

    public List<List<Integer>> result = new ArrayList<>();
    public boolean[] isVisited;

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> current =  new ArrayList<>();
        dfs(nums,0,current);
        return result;
    }

    public void dfs(int[] nums, int start, List<Integer> current){
        result.add(new ArrayList<>(current));
        for(int i = start; i<nums.length; i++){
            current.add(nums[i]);
            dfs(nums,i+1,current);
            current.remove(current.size()-1);
        }
    }
}
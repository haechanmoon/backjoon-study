/*
sudo
use dfs.
for(int -> nums.length){
    num[0]}
dfs쓰는데 , for문안에 들어가면 될 것 같고, int++하면 될 것 같은데? 
아니면 숫자                                                                                                                                                                                                                                                                                             "
*/


class Solution {

    public List<List<Integer>> result = new ArrayList<>();
    public boolean[] visited;

    public List<List<Integer>> permute(int[] nums) {
        visited = new boolean[nums.length];
        List<Integer> current = new ArrayList<>();
        dfs(nums,0,current);

        return result;
    }
//1,2,3 1,3,2 2,1,3 2,3,1 3,1,2 3,2,1
    private void dfs(int[] nums, int index, List<Integer> current){
        if(index==nums.length){
            result.add(new ArrayList<>(current));
            return ;
        }

        for(int i = 0 ;i<nums.length;i++){
            if(visited[i]){
                continue;
            }

            visited[i] = true;
            current.add(nums[i]);

            dfs(nums,index+1,current);

            visited[i] = false;
            current.remove(current.size()-1);
        }
    }
}
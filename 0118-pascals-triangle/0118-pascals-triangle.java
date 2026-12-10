class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i<numRows; i++){
            List<Integer> list = new ArrayList<>();
            list.add(1);
            if(i>0){
                for(int j =1;j<i;j++){
                int prev = result.get(i-1).get(j-1);
                int next = result.get(i-1).get(j);
                list.add(prev+next);
                }
                list.add(1);
            }
            result.add(list);    
        } 
        return result;
    }
}
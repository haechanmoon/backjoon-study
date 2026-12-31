/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */




class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null){
            return result;
        }

        TreeNode cur = root;
        Queue<TreeNode> que = new LinkedList<>();
        que.offer(cur);
        while(!que.isEmpty()){
            int size = que.size();
            List<Integer> levels = new ArrayList<>();
            for(int i = 0 ;i<size;i++){
                TreeNode node= que.poll();
                if(result.size()%2==0){
                    levels.addLast(node.val);
                } else{
                    levels.addFirst(node.val);
                }
                
                if(node.left!=null){
                    que.offer(node.left);
                }
                if(node.right != null){
                    que.offer(node.right);
                }
            }
            result.add(levels);
        }
        return result;
    }
    
}
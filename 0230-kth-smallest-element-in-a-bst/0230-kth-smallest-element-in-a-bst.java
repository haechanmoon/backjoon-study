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
 /*
 이진탐색트리는 그거잖아. 그 좌에는 작은거..우에는 큰거. 
와. 이거 진짜 중위순회잖아. ㅋㅋ 와. 이거 머임? 걍 준위순회 해서 스택만든다음에
걍요리조리 조리하면될것같은데? 
 */
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        int count =0;
        while(cur!=null||!stack.isEmpty()){
            while(cur!=null){
                stack.push(cur);
                cur = cur.left;
            }

            cur = stack.pop();
            count++;
            
            if(count==k){
                return cur.val;
            }

            cur = cur.right;
        }
        return -1;
    }
}
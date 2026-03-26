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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result=new ArrayList<Integer>();
        rightview(root,result,0);
        return result;
    }
    public void rightview(TreeNode node,List<Integer> result,int currDepth){
        if(node==null){
            return;
        }
        if(currDepth==result.size()){
            result.add(node.val);
        }
        rightview(node.right,result,currDepth+1);
        rightview(node.left,result,currDepth+1);
    }
}
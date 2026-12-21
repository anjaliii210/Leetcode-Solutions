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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();  //for final ans
        if(root==null) return ans;
        Queue<TreeNode> q=new LinkedList<>(); //to keep elements in check- no op associated with queue
        q.add(root);
        while(q.size()>0){
            int levelsize=q.size();
            List<Integer> level=new ArrayList<>();//list for a level
            for(int i=0;i<levelsize;i++)
            {
                TreeNode temp=q.poll();   //take a node from queue
                level.add(temp.val);   //add the node to current level
                //add its children to the queue to process next time
                if(temp.left!=null) q.add(temp.left);
                if(temp.right!=null) q.add(temp.right);
            }
            ans.add(level);  //add level to final ans list
        }
        return ans;
    }
}
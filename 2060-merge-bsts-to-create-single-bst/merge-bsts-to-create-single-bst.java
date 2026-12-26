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

    HashMap<Integer, TreeNode> map = new HashMap<>();
    HashSet<Integer> leaves = new HashSet<>();

    public TreeNode canMerge(List<TreeNode> trees) {

        for(TreeNode root : trees) {

            map.put(root.val, root);

            if(root.left != null) {
                leaves.add(root.left.val);
            }

            if(root.right != null) {
                leaves.add(root.right.val);
            }
        }

        TreeNode root = null;

        for(TreeNode node : trees) {
            if(!leaves.contains(node.val)) {
                root = node;
                break;
            }
        }

        if(root == null) {
            return null;
        }

        map.remove(root.val);

        if(!dfs(root, Long.MIN_VALUE, Long.MAX_VALUE)) {
            return null;
        }

        if(!map.isEmpty()) {
            return null;
        }

        return root;
    }

    public boolean dfs(TreeNode root, long min, long max) {

        if(root == null) {
            return true;
        }

        if(root.val <= min || root.val >= max) {
            return false;
        }

        if(root.left == null && root.right == null &&
           map.containsKey(root.val)) {

            TreeNode node = map.get(root.val);

            root.left = node.left;
            root.right = node.right;

            map.remove(root.val);
        }

        return dfs(root.left, min, root.val) &&
               dfs(root.right, root.val, max);
    }
}

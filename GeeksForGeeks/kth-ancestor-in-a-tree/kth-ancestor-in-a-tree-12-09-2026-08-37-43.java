/* Definition for Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int data) {
        data = data;
        left = right = null;
    }
};
*/

class Solution {
    Map<Node , Node> mp = new HashMap<>();
    Node curr = null;
    public void dfs(Node root , int node){
        if(root == null)
            return;
        if(root.data == node)
            curr = root;
        if(root.left != null)
            mp.put(root.left , root);
        if(root.right != null)
            mp.put(root.right , root);
        dfs(root.left , node);
        dfs(root.right , node);
    }
    public int kthAncestor(Node root, int k, int node) {
        dfs(root , node);
        while(k-- > 0){
            curr = mp.get(curr);
        }
        return curr != null ? curr.data : -1;
    }
}
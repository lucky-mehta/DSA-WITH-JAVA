
package TREE;

class TreeNode {
  int val;
  TreeNode left;
  TreeNode right;

  TreeNode(int val) {
    this.val = val;
  }
}

public class sameTree {

  public boolean isSameTree(TreeNode p, TreeNode q) {

    if (p == null && q == null)
      return true;

    if (p == null || q == null)
      return false;

    if (p.val != q.val)
      return false;

    return isSameTree(p.left, q.left)
        && isSameTree(p.right, q.right);
  }

  public static void main(String[] args) {

    // First Tree
    TreeNode p = new TreeNode(1);
    p.left = new TreeNode(2);
    p.right = new TreeNode(3);

    // Second Tree
    TreeNode q = new TreeNode(1);
    q.left = new TreeNode(2);
    q.right = new TreeNode(3);

    sameTree obj = new sameTree();

    System.out.println(obj.isSameTree(p, q));
  }
}

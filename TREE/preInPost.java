package TREE;

public class preInPost {
  // public static void pip(int n) {
  // if (n == 0)
  // return;
  // System.out.println("Pre" + n); // pre
  // pip(n - 1);
  // System.out.println("In" + n); // In
  // pip(n - 1);
  // System.out.println("Post" + n); // Post
  // }

  public static class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
      this.data = data;
    }
  }

  public static void nthLevel(Node root, int n) {
    if (root == null)
      return;
    if (n == 1)
      System.out.print(root.data + " ");
    nthLevel(root.left, n - 1);
    nthLevel(root.right, n - 1);
  }

  public static void preorder(Node root) {
    // preorder is root left right
    if (root == null) {
      return;
    }
    System.out.println(root.data);
    preorder(root.left);
    preorder(root.right);
  }

  public static void inorder(Node root) {
    // Inorder is left node right
    if (root == null)
      return;
    inorder(root.left);
    System.out.println(root.data);
    inorder(root.right);
  }

  public static void postorder(Node root) {
    // Postorder is left right node
    if (root == null)
      return;
    postorder(root.left);
    postorder(root.right);
    System.out.println(root.data);

  }

  public static void main(String[] args) {
    Node root = new Node(1);
    Node a = new Node(2);
    Node b = new Node(3);
    root.left = a;
    root.right = b;
    Node c = new Node(4);
    Node d = new Node(5);
    a.left = c;
    a.right = d;
    Node e = new Node(6);
    Node f = new Node(7);
    b.left = e;
    b.right = f;
    System.out.println("Preorder is:");
    preorder(root);
    System.out.println("Inorder is:");
    inorder(root);
    System.out.println("Postorder is:");
    postorder(root);
    System.out.println("nthLevel is:");
    nthLevel(root, 2);
  }
}

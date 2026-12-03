package ca2.tree;

import ca2.model.Employee;

// one node of our binary tree, stores 1 employee plus left and right child
public class TreeNode {
    private final Employee data;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(Employee data) {
        this.data = data;
    }

    public Employee getData() {
        return data;
    }

    public TreeNode getLeft() {
        return left;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }
}
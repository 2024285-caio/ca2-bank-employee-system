package ca2.tree;

import ca2.model.Employee;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// binary tree for bank hierarchy using level-order (BFS) with a FIFO queue like in class
public class EmployeeBinaryTree {
    private TreeNode root;

    // insert using level-order: left child first, then right child, then move to next node in queue
    public void insertLevelOrder(Employee employee) {
        if (employee == null) {
            return;
        }
        TreeNode newNode = new TreeNode(employee);
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            } else {
                queue.add(current.getLeft());
            }

            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            } else {
                queue.add(current.getRight());
            }
        }
    }

    // level-order traversal using queue, returns lines with level number so hierarchy is easy to read
    public List<String> getLevelOrderHierarchy() {
        List<String> lines = new ArrayList<>();
        if (root == null) {
            return lines;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int level = 1;

        while (!queue.isEmpty()) {
            int nodesInLevel = queue.size();
            for (int i = 0; i < nodesInLevel; i++) {
                TreeNode current = queue.poll();
                Employee emp = current.getData();
                lines.add(String.format("[Level %d] %s", level, emp.toString()));

                if (current.getLeft() != null) {
                    queue.add(current.getLeft());
                }
                if (current.getRight() != null) {
                    queue.add(current.getRight());
                }
            }
            level++;
        }
        return lines;
    }

    // height in levels (1 node = height 1, 20 nodes = height 5)
    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // count total nodes in the tree recursively
    public int getNodeCount() {
        return countNodes(root);
    }

    private int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }
}
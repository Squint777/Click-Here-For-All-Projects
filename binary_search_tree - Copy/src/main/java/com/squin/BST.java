package com.squin;

import java.util.ArrayList;

public class BST {
    TreeNode root = null;

    public void insert(Number data) {
        root = insert(root, data);
    }

    private TreeNode insert(TreeNode root, Number data) {
        if (root == null) {
            return new TreeNode(data);
        } else if (data.doubleValue() < root.data.doubleValue()) {
            root.left = insert(root.left, data);
        } else if (data.doubleValue() >= root.data.doubleValue()) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public void delete(Number data) {
        root = delete(root, data);
    }

    private TreeNode delete(TreeNode root, Number data) {
        if (root == null) {
            return null;
        } else if (root.data.equals(data)) {
            if (root.right == null && root.left == null) {
                return null;
            } else if (root.right != null && root.left == null) {
                return root.right;
            } else if (root.left != null && root.right == null) {
                return root.left;
            } else if (root.right != null && root.left != null) {
                Number temp = getMin(root.right).data;
                root.right = delete(root.right, temp);
                root.data = temp;
            }
        } else {

            if (data.doubleValue() >= root.data.doubleValue())
                root.right = delete(root.right, data);
            else if (data.doubleValue() < root.data.doubleValue())
                root.left = delete(root.left, data);
        }
        return root;
    }

    public TreeNode getMin(TreeNode root) {
        if (root.left == null) {
            return root;
        }
        return getMin(root.left);
    }

    public TreeNode getMax(TreeNode root) {
        if (root.right == null)
            return root;
        return getMax(root.right);
    }

    public void printInOrderLeftToRight() {
        printInOrderLeftToRight(this.root);
    }

    private void printInOrderLeftToRight(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrderLeftToRight(root.left);
        System.out.print(root.data);
        printInOrderLeftToRight(root.right);
    }

    public void printPreOrderLeftToRight() {
        printPreOrderLeftToRight(this.root);
    }

    private void printPreOrderLeftToRight(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data);
        printInOrderLeftToRight(root.left);
        printInOrderLeftToRight(root.right);
    }

    public void printPostOrderLeftToRight() {
        printPostOrderLeftToRight(this.root);
    }

    private void printPostOrderLeftToRight(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrderLeftToRight(root.left);
        printInOrderLeftToRight(root.right);
        System.out.print(root.data);
    }

    public void printInOrderRightToLeft() {
        printInOrderRightToLeft(this.root);
    }

    private void printInOrderRightToLeft(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrderRightToLeft(root.right);
        System.out.print(root.data);
        printInOrderRightToLeft(root.left);
    }

    public void printPreOrderRightToLeft() {
        printPreOrderRightToLeft(this.root);
    }

    private void printPreOrderRightToLeft(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data);
        printInOrderRightToLeft(root.right);
        printInOrderRightToLeft(root.left);
    }

    public void printPostOrderRightToLeft() {
        printPostOrderRightToLeft(this.root);
    }

    private void printPostOrderRightToLeft(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrderRightToLeft(root.right);
        printInOrderRightToLeft(root.left);
        System.out.print(root.data);
    }

    public void printBreadthLeftToRight() {
        printBreadthLeftToRight(root);
    }

    private void printBreadthLeftToRight(TreeNode root) {
        DoubleLinkedList<TreeNode> list = new DoubleLinkedList<TreeNode>();
        if (root != null)
            list.insertLast(root);
        while (list.count > 0) {
            TreeNode top = list.head.data; // the data of the type "TreeNode"
            System.out.print(top.data + " ");
            if (top.left != null)
                list.insertLast(top.left);
            if (top.right != null)
                list.insertLast(top.right);
            list.deleteFirst();

        }
    }

    public void printBreadthRightToLeft() {
        printBreadthRightToLeft(root);
    }

    private void printBreadthRightToLeft(TreeNode root) {
        DoubleLinkedList<TreeNode> list = new DoubleLinkedList<TreeNode>();
        if (root != null)
            list.insertLast(root);
        while (list.count > 0) {
            TreeNode top = list.head.data; // the data of the type "TreeNode"
            System.out.print(top.data + " ");
            if (top.right != null)
                list.insertLast(top.right);
            if (top.left != null)
                list.insertLast(top.left);
            list.deleteFirst();
        }
    }

    public Integer getSize() {
        if (root == null)
            return 0;
        return getSize(root);
    }

    private Integer getSize(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + getSize(root.right) + getSize(root.left);
    }

    public Integer getSizeLeft() {
        if (root == null)
            return 0;
        return getSize(root.left);
    }

    public Integer getSizeRight() {
        if (root == null)
            return 0;
        return getSize(root.right);
    }
}

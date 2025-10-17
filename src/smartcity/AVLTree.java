package smartcity;

import java.util.ArrayList;
import java.util.List;

public class AVLTree {
    private AVLNode root;

    public void insert(Location key) { root = insertRec(root, key); }

    private AVLNode insertRec(AVLNode node, Location key) {
        if (node == null) return new AVLNode(key);
        if (key.compareTo(node.key) < 0) node.left = insertRec(node.left, key);
        else if (key.compareTo(node.key) > 0) node.right = insertRec(node.right, key);
        else return node;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1 && key.compareTo(node.left.key) < 0) return rightRotate(node);
        if (balance < -1 && key.compareTo(node.right.key) > 0) return leftRotate(node);
        if (balance > 1 && key.compareTo(node.left.key) > 0) { node.left = leftRotate(node.left); return rightRotate(node); }
        if (balance < -1 && key.compareTo(node.right.key) < 0) { node.right = rightRotate(node.right); return leftRotate(node); }
        return node;
    }

    public void delete(Location key) { root = deleteRec(root, key); }

    private AVLNode deleteRec(AVLNode node, Location key) {
        if (node == null) return null;
        if (key.compareTo(node.key) < 0) node.left = deleteRec(node.left, key);
        else if (key.compareTo(node.key) > 0) node.right = deleteRec(node.right, key);
        else {
            if (node.left == null || node.right == null) {
                AVLNode temp = (node.left == null) ? node.right : node.left;
                if (temp == null) node = null; else node = temp;
            } else {
                AVLNode succ = minValueNode(node.right);
                node.key = succ.key;
                node.right = deleteRec(node.right, succ.key);
            }
        }
        if (node == null) return null;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);
        if (balance > 1 && getBalance(node.left) >= 0) return rightRotate(node);
        if (balance > 1 && getBalance(node.left) < 0) { node.left = leftRotate(node.left); return rightRotate(node); }
        if (balance < -1 && getBalance(node.right) <= 0) return leftRotate(node);
        if (balance < -1 && getBalance(node.right) > 0) { node.right = rightRotate(node.right); return leftRotate(node); }
        return node;
    }

    private AVLNode minValueNode(AVLNode node) { while (node.left != null) node = node.left; return node; }
    private int height(AVLNode node) { return node == null ? 0 : node.height; }
    private int getBalance(AVLNode node) { return node == null ? 0 : height(node.left) - height(node.right); }

    private AVLNode rightRotate(AVLNode y) { AVLNode x = y.left; AVLNode T2 = x.right; x.right = y; y.left = T2; y.height = Math.max(height(y.left), height(y.right))+1; x.height = Math.max(height(x.left), height(x.right))+1; return x; }
    private AVLNode leftRotate(AVLNode x) { AVLNode y = x.right; AVLNode T2 = y.left; y.left = x; x.right = T2; x.height = Math.max(height(x.left), height(x.right))+1; y.height = Math.max(height(y.left), height(y.right))+1; return y; }

    public List<Location> inOrder() { List<Location> out = new ArrayList<>(); inOrderRec(root, out); return out; }
    private void inOrderRec(AVLNode node, List<Location> out) { if (node == null) return; inOrderRec(node.left, out); out.add(node.key); inOrderRec(node.right, out); }
}
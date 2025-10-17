package smartcity;

class AVLNode {
    Location key;
    AVLNode left, right;
    int height;

    AVLNode(Location key) { this.key = key; this.height = 1; }
}
package trees;

import model.DestinationNode;

public class DestinationBST {

    public DestinationNode insert(DestinationNode root, String name) {

        if (root == null) {
            return new DestinationNode(name);
        }

        if (name.compareTo(root.name) < 0) {
            root.left = insert(root.left, name);
        } else {
            root.right = insert(root.right, name);
        }

        return root;
    }

    public boolean search(DestinationNode root, String key) {

        if (root == null) {
            return false;
        }

        if (root.name.equals(key)) {
            return true;
        }

        if (key.compareTo(root.name) < 0) {
            return search(root.left, key);
        }

        return search(root.right, key);
    }
}
import java.util.Iterator;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST.Entry<K, V>> {

    // Public entry class so iteration can expose both key and value
    public static class Entry<K, V> {
        private K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    private Node root;
    private int size;

    private class Node {
        private K key;
        private V val;
        private Node left, right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public int size() {
        return size;
    }

    // Iterative put
    public void put(K key, V val) {
        Node newNode = new Node(key, val);
        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;
        while (true) {
            int cmp = key.compareTo(current.key);
            if (cmp < 0) {
                if (current.left == null) {
                    current.left = newNode;
                    size++;
                    return;
                }
                current = current.left;
            } else if (cmp > 0) {
                if (current.right == null) {
                    current.right = newNode;
                    size++;
                    return;
                }
                current = current.right;
            } else {
                // Key exists — update value
                current.val = val;
                return;
            }
        }
    }

    // Iterative get
    public V get(K key) {
        Node current = root;
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp < 0) current = current.left;
            else if (cmp > 0) current = current.right;
            else return current.val;
        }
        return null;
    }

    // Iterative delete
    public void delete(K key) {
        Node parent = null;
        Node current = root;
        boolean isLeftChild = false;

        // Find the node to delete
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp < 0) {
                parent = current;
                isLeftChild = true;
                current = current.left;
            } else if (cmp > 0) {
                parent = current;
                isLeftChild = false;
                current = current.right;
            } else {
                break; // found
            }
        }

        if (current == null) return; // key not found

        // Case 1: Node has no children
        if (current.left == null && current.right == null) {
            if (parent == null) root = null;
            else if (isLeftChild) parent.left = null;
            else parent.right = null;
        }
        // Case 2: Node has only right child
        else if (current.left == null) {
            if (parent == null) root = current.right;
            else if (isLeftChild) parent.left = current.right;
            else parent.right = current.right;
        }
        // Case 3: Node has only left child
        else if (current.right == null) {
            if (parent == null) root = current.left;
            else if (isLeftChild) parent.left = current.left;
            else parent.right = current.left;
        }
        // Case 4: Node has two children — find in-order successor (iterative)
        else {
            Node successorParent = current;
            Node successor = current.right;
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }
            // Replace current's key/val with successor's
            current.key = successor.key;
            current.val = successor.val;
            // Delete the successor
            if (successorParent == current) {
                successorParent.right = successor.right;
            } else {
                successorParent.left = successor.right;
            }
        }
        size--;
    }

    // In-order iterator using explicit stack (no recursion)
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator();
    }

    private class InOrderIterator implements Iterator<Entry<K, V>> {
        private Stack<Node> stack = new Stack<>();

        public InOrderIterator() {
            pushLeft(root);
        }

        private void pushLeft(Node node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public Entry<K, V> next() {
            Node node = stack.pop();
            pushLeft(node.right);
            return new Entry<>(node.key, node.val);
        }
    }
}
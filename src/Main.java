public class Main {
    public static void main(String[] args) {
        // --- BST Demo ---
        BST<Integer, String> tree = new BST<>();
        tree.put(5, "five");
        tree.put(3, "three");
        tree.put(7, "seven");
        tree.put(1, "one");
        tree.put(4, "four");
        tree.put(6, "six");
        tree.put(9, "nine");

        System.out.println("BST size: " + tree.size());
        System.out.println("\nIn-order traversal (key and value):");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        tree.delete(3);
        System.out.println("\nAfter deleting key 3:");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
        System.out.println("BST size after delete: " + tree.size());

        // --- HashTable Demo ---
        System.out.println("\n--- MyHashTable Demo ---");
        MyTestingClass.main(args);
    }
}

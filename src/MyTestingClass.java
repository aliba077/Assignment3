import java.util.Random;

public class MyTestingClass {
    private String name;
    private int id;

    public MyTestingClass(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Custom hashCode — NOT using Objects.hash()
    // Using polynomial rolling hash on name + id
    @Override
    public int hashCode() {
        int hash = 0;
        int prime = 31;
        for (int i = 0; i < name.length(); i++) {
            hash = hash * prime + name.charAt(i);
        }
        hash = hash * prime + id;
        return Math.abs(hash);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public String toString() {
        return "MyTestingClass{name='" + name + "', id=" + id + "}";
    }

    public static void main(String[] args) {
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();

        Random random = new Random();
        String[] names = {"Alice", "Bob", "Charlie", "Diana", "Eve",
                "Frank", "Grace", "Hank", "Ivy", "Jack"};

        // Add 10000 random elements
        for (int i = 0; i < 10000; i++) {
            String name = names[random.nextInt(names.length)] + random.nextInt(100000);
            int id = random.nextInt(100000);
            MyTestingClass key = new MyTestingClass(name, id);
            Student value = new Student("Student" + i, random.nextInt(5) + 1);
            table.put(key, value);
        }

        System.out.println("Total elements inserted: 10000");
        System.out.println("Actual unique elements: " + table.getSize());
        System.out.println("\nBucket distribution:");
        table.printBucketSizes();
    }
}
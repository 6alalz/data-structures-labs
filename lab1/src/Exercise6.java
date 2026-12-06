import java.util.Vector;

public class Exercise6 {
    public static void main(String[] args) {
        Vector<String> v2 = new Vector<>(5);
        v2.addElement("Apple");
        v2.addElement("Banana");
        v2.addElement("Cherry");

        System.out.println("Before trim - Size: " + v2.size() + ", Capacity: " + v2.capacity());
        v2.trimToSize();
        System.out.println("After trim - Size: " + v2.size() + ", Capacity: " + v2.capacity());
    }
}
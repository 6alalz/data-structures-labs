import java.util.Vector;

public class Exercise5 {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>(4);
        v.addElement("Apple");
        v.addElement("Banana");
        v.addElement("Cherry");
        v.addElement("Date");
        v.addElement("Elderberry");

        v.setElementAt("Blueberry", 1);

        try {
            v.setElementAt("Fig", 10);
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.toString());
        }
    }
}
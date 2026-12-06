import java.util.Vector;

public class Exercise4 {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>(4);
        v.addElement("Apple");
        v.addElement("Banana");
        v.addElement("Cherry");
        v.addElement("Date");
        v.addElement("Elderberry");

        for (int i = 0; i < v.size(); i++) {
            String element = (String) v.elementAt(i);
            System.out.println(element);
        }
    }
}
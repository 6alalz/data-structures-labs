import java.util.function.BooleanSupplier;

/**
 * CECS 281 - Data Structures | Lab: Linked Lists
 * SELF-CHECK TESTER - run this file to see which of your methods already work.
 * Do NOT edit. Each line shows PASS or FAIL; a crashed method (exception) is reported as FAIL.
 */
public class LabTest {

    static int passed = 0, total = 0;

    /** Builds a list holding the given values, in order, using only the given addNodeFront. */
    static SinglyLinkedList build(int... v) {
        SinglyLinkedList l = new SinglyLinkedList();
        for (int i = v.length - 1; i >= 0; i--) l.addNodeFront(v[i]);
        return l;
    }

    static void test(String name, BooleanSupplier t) {
        total++;
        try {
            if (t.getAsBoolean()) { passed++; System.out.println("  PASS  " + name); }
            else                  {           System.out.println("  FAIL  " + name); }
        } catch (Exception e) {
            System.out.println("  FAIL  " + name + "   (exception: " + e.getClass().getSimpleName() + ")");
        }
    }

    static boolean is(SinglyLinkedList l, String text, int size) {
        return l.asText().equals(text) && l.size() == size;
    }

    public static void main(String[] args) {

        System.out.println("PART B - Traversal");
        test("B1 length()",   () -> build(10, 20, 50).length() == 3 && new SinglyLinkedList().length() == 0);
        test("B2 sum()",      () -> build(10, 20, 50).sum() == 80 && new SinglyLinkedList().sum() == 0);
        test("B3 search()",   () -> { SinglyLinkedList l = build(10, 20, 50);
                                      return l.search(10) && l.search(50) && !l.search(99)
                                             && !new SinglyLinkedList().search(1); });
           }
}

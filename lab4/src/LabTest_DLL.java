import java.io.OutputStream;
import java.io.PrintStream;
import java.util.function.BooleanSupplier;

/**
 * CECS 281 - Data Structures | Lab: Doubly and Circular Linked Lists
 * SELF-CHECK TESTER - run this file to see which of your methods already work.
 * Do NOT edit. Every check builds fresh lists, verifies BOTH directions (next and prev), head, tail and size.
 * A method that throws an exception, or never finishes (infinite loop, 2-second limit), is reported as FAIL.
 */
public class LabTest_DLL {

    static final PrintStream REAL = System.out;
    static int passed = 0, total = 0;

    // ---------- infrastructure ----------
    static class OutputLimit extends RuntimeException { }

    /** Collects printed text, but stops runaway output (an endless printing loop) after 4000 characters. */
    static class Limited extends OutputStream {
        private final StringBuilder sb = new StringBuilder();
        @Override public void write(int b) {
            if (sb.length() >= 4000) throw new OutputLimit();
            sb.append((char) b);
        }
        @Override public String toString() { return sb.toString(); }
    }

    static String capture(Runnable r) {
        Limited buf = new Limited();
        System.setOut(new PrintStream(buf, true));
        try { r.run(); }
        catch (OutputLimit e) { return "<<endless output - infinite loop?>>"; }
        finally { System.setOut(REAL); }
        return buf.toString();
    }

    static void test(String name, BooleanSupplier check) {
        total++;
        final boolean[] ok = { false };
        final String[] problem = { null };
        Thread th = new Thread(() -> {
            try { ok[0] = check.getAsBoolean(); }
            catch (Throwable e) { problem[0] = e.getClass().getSimpleName(); }
        });
        th.setDaemon(true);
        th.start();
        try { th.join(2000); } catch (InterruptedException ignored) { }
        System.setOut(REAL);
        if (th.isAlive())            REAL.println("  FAIL  " + name + "   (timed out - infinite loop?)");
        else if (problem[0] != null) REAL.println("  FAIL  " + name + "   (exception: " + problem[0] + ")");
        else if (ok[0])              { passed++; REAL.println("  PASS  " + name); }
        else                         REAL.println("  FAIL  " + name);
    }

    // ---------- helpers ----------
    static DoublyLinkedList build(int... v) {                 // uses only the given push()
        DoublyLinkedList l = new DoublyLinkedList();
        for (int i = v.length - 1; i >= 0; i--) l.push(v[i]);
        return l;
    }
    static CircularDLL buildC(int... v) {                     // uses only the given append()
        CircularDLL c = new CircularDLL();
        for (int x : v) c.append(x);
        return c;
    }
    static String reverseText(String s) {
        if (s.isEmpty()) return "";
        String[] a = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = a.length - 1; i >= 0; i--) { sb.append(a[i]); if (i > 0) sb.append(' '); }
        return sb.toString();
    }
    /** forward text, backward text, size, and both ends (head.prev == null, tail.next == null). */
    static boolean is(DoublyLinkedList l, String fwd, int size) {
        boolean ends = fwd.isEmpty()
                ? (l.getHead() == null && l.getTail() == null)
                : (l.getHead() != null && l.getTail() != null && l.getHead().prev == null && l.getTail().next == null);
        return ends && l.asText().equals(fwd) && l.asTextBackward().equals(reverseText(fwd)) && l.size() == size;
    }
    /** forward text, backward text, size, and the wrap-around links (tail.next == head, head.prev == tail). */
    static boolean isC(CircularDLL c, String fwd, int size) {
        boolean links = fwd.isEmpty()
                ? c.getHead() == null
                : (c.getHead().prev.next == c.getHead() && c.getHead().next.prev == c.getHead());
        return links && c.asText().equals(fwd) && c.asTextBackward().equals(reverseText(fwd)) && c.size() == size;
    }

    // ---------- the checks ----------
    public static void main(String[] args) {

        System.out.println("PART B - Traversal");
        test("B1 displayBackward()", () -> {
            String out = capture(() -> build(5, 45, 3, 1).displayBackward());
            String empty = capture(() -> new DoublyLinkedList().displayBackward());
            return out.trim().equals("DLL (Backward): 1 3 45 5") && empty.trim().equals("DLL (Backward):");
        });
        test("B2 length()", () -> build(5, 45, 3, 1).length() == 4 && build(7).length() == 1
                                  && new DoublyLinkedList().length() == 0);
       
        System.out.println("PART C - Circular list");
        test("C1 displayForward()", () -> {
            String a = capture(() -> buildC(10, 20, 30, 40).displayForward());
            String b = capture(() -> new CircularDLL().displayForward());
            String c = capture(() -> buildC(7).displayForward());
            return a.trim().equals("CDLL Forward: 10 20 30 40") && b.trim().equals("CDLL is empty")
                && c.trim().equals("CDLL Forward: 7");
        });
        test("C2 length()", () -> buildC(10, 20, 30, 40).length() == 4 && buildC(7).length() == 1
                                  && new CircularDLL().length() == 0);
            
}}

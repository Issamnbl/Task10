public class Main {
    public static void main(String[] args) {
        String a = "Wow";
        String b = a;
        String c = "Hello";
        String d = "Wow!";

        boolean b1 = a == b;             // true (same reference)
        boolean b2 = d.equals(b + "!");  // true ("Wow!" == "Wow" + "!")
        boolean b3 = !c.equals(a);       // true because "Hello" != "Wow"

        if (b1 && b2 && b3) {
            System.out.println("Success!");
        }
    }
}


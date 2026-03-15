package cat.itacademy.s1_06.n1.ex1;

public class NoGenericMethods {

    private final Object element1;
    private final Object element2;
    private final Object element3;

    public NoGenericMethods(Object element1, Object element2, Object element3) {
        this.element1 = element1;
        this.element2 = element2;
        this.element3 = element3;
    }

    public Object getElement1() { return element1; }
    public Object getElement2() { return element2; }
    public Object getElement3() { return element3; }

    @Override
    public String toString() {
        return "NoGenericMethods{" + element1 + ", " + element2 + ", " + element3 + "}";
    }

    public static void main(String[] args) {
        // Same type - Strings
        NoGenericMethods strings = new NoGenericMethods("Hello", "World", "Java");
        System.out.println("Element 1: " + strings.getElement1());
        System.out.println("Element 2: " + strings.getElement2());
        System.out.println("Element 3: " + strings.getElement3());

        System.out.println("─".repeat(40));

        // Mixed types - showing the problem without generics
        // We lose type safety — no compile-time check!
        NoGenericMethods mixed = new NoGenericMethods("Text", 42, 3.14);
        System.out.println("Element 1: " + mixed.getElement1());
        System.out.println("Element 2: " + mixed.getElement2());
        System.out.println("Element 3: " + mixed.getElement3());

        // Requires manual casting — risk of ClassCastException!
        String value = (String) mixed.getElement1();
        System.out.println("Casted value: " + value);
    }
}
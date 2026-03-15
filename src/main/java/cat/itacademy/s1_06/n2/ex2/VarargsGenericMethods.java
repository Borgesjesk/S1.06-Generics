package cat.itacademy.s1_06.n2.ex2;

import cat.itacademy.s1_06.n1.ex2.Person;

public class VarargsGenericMethods {

    @SafeVarargs
    public final <T> void printAll(T... elements) {
        System.out.println("Number of elements: " + elements.length);
        for (T element : elements) {
            System.out.println("  - " + element);
        }
    }

    public static void main(String[] args) {
        VarargsGenericMethods methods = new VarargsGenericMethods();

        Person person = new Person("Jessica", "Borges", 30);

        System.out.println("─".repeat(40));
        System.out.println("Three Strings:");
        methods.printAll("Hello", "World", "Java");

        System.out.println("─".repeat(40));
        System.out.println("Five Integers:");
        methods.printAll(1, 2, 3, 4, 5);

        System.out.println("─".repeat(40));
        System.out.println("Mixed via Object:");
        methods.printAll(person, "text", 42, true, 3.14);
    }
}
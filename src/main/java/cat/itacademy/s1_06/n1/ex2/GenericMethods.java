package cat.itacademy.s1_06.n1.ex2;

public class GenericMethods {

    public <T, U, V> void printElements(T element1, U element2, V element3) {
        System.out.println("Element 1: " + element1);
        System.out.println("Element 2: " + element2);
        System.out.println("Element 3: " + element3);
    }

    public static void main(String[] args) {
        GenericMethods genericMethods = new GenericMethods();

        Person person = new Person("Jessica", "Borges", 30);
        String text = "Hello Generics!";
        int number = 42;

        System.out.println("─".repeat(40));
        System.out.println("Person + String + Integer:");
        genericMethods.printElements(person, text, number);

        System.out.println("─".repeat(40));
        System.out.println("String + Integer + Double:");
        genericMethods.printElements("Java", 21, 3.14);

        System.out.println("─".repeat(40));
        System.out.println("Any order works!");
        genericMethods.printElements(100, person, true);
    }
}
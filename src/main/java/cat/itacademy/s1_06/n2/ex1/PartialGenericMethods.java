package cat.itacademy.s1_06.n2.ex1;

import cat.itacademy.s1_06.n1.ex2.Person;

public class PartialGenericMethods {

    public <T, U> void printElements(String fixedElement, T element2, U element3) {
        System.out.println("Fixed String: " + fixedElement);
        System.out.println("Element 2:    " + element2);
        System.out.println("Element 3:    " + element3);
    }

    public static void main(String[] args) {
        PartialGenericMethods methods = new PartialGenericMethods();

        Person person = new Person("Jessica", "Borges", 30);

        System.out.println("─".repeat(40));
        System.out.println("String + Person + Integer:");
        methods.printElements("Hello Generics!", person, 42);

        System.out.println("─".repeat(40));
        System.out.println("String + Double + Boolean:");
        methods.printElements("Fixed value", 3.14, true);
    }
}
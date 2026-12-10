
/**
 * Tests the Census and Person classes.
 */
public class Driver {

    public static void main(String[] args) {

        Census census = new Census();

        Person p1 = new Person(181, 22, true);
        Person p2 = new Person(170, 24, false);
        Person p3 = new Person(190, 30, true);
        Person p4 = new Person(175, 21, true);

        census.addPerson(p1);
        census.addPerson(p2);
        census.addPerson(p3);
        census.addPerson(p4);

        System.out.println("All people:");
        System.out.println(census);

        System.out.println("Total: " + census.countPeople());
        System.out.println("Males: " + census.countMales());
        System.out.println("Females: " + census.countFemales());

        census.removePerson(p3);

        System.out.println("\nAfter removing person 3:");
        System.out.println(census);
        System.out.println("Total: " + census.countPeople());

        // Add person 3 back to the census
        census.addPerson(p3);

// Sort by age
        census.sortOnAge();
        System.out.println("\nSorted by age:");
        System.out.println(census);

// Sort by height
        census.sortOnHeight();
        System.out.println("\nSorted by height:");
        System.out.println(census);

// Sort by gender
        census.sortOnGender();
        System.out.println("\nSorted by gender:");
        System.out.println(census);
    }
}

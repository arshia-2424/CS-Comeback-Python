import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

/**
 * Manages a collection of people.
 */
public class Census {

    private List<Person> people = new ArrayList<Person>();

    /**
     * Adds a person to the census.
     */
    public void addPerson(Person person) {
        people.add(person);
    }

    /**
     * Removes a person from the census.
     */
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    /**
     * Returns the total number of people.
     */
    public int countPeople() {
        return people.size();
    }

    /**
     * Returns the number of males.
     */
    public int countMales() {
        int count = 0;

        for (Person person : people) {
            if (person.getGender()) {
                count++;
            }
        }

        return count;
    }

    /**
     * Returns the number of females.
     */
    public int countFemales() {
        int count = 0;

        for (Person person : people) {
            if (!person.getGender()) {
                count++;
            }
        }

        return count;
    }

    /**
     * Sorts people by age.
     */
    public void sortOnAge() {
        Collections.sort(people, new Comparator<Person>() {

            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });
    }

    /**
     * Sorts people by height.
     */
    public void sortOnHeight() {
        Collections.sort(people, new Comparator<Person>() {

            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.getHeight(), p2.getHeight());
            }
        });
    }

    /**
     * Sorts people by gender.
     */
    public void sortOnGender() {
        Collections.sort(people, new Comparator<Person>() {

            @Override
            public int compare(Person p1, Person p2) {
                return Boolean.compare(p1.getGender(), p2.getGender());
            }
        });
    }

    /**
     * Returns the details of all people.
     */
    @Override
    public String toString() {
        String result = "";

        for (Person person : people) {
            result += person.toString() + "\n";
        }

        return result;
    }
}
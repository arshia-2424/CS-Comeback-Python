
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.stream.IntStream;
import java.util.stream.Collectors;

public class Driver {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<Student>();

        students.add(new Student(1, "JJ. Jognson", 38));
        students.add(new Student(2, "P. Tibbs", 48));
        students.add(new Student(3, "W. Major", 28));
        students.add(new Student(4, "P. Turner", 60));
        students.add(new Student(5, "A. Ball", 20));
        students.add(new Student(6, "B. Smithy", 90));
        students.add(new Student(7, "R. Jules", 71));
        students.add(new Student(8, "T. Verne", 97));

        // Task 1 - Print all students
        students.stream()
                .forEach(System.out::println);

        // Task 2 - Students above 70
        System.out.println("\nStudents above 70:");

        students.stream()
                .filter(s -> s.getGrade() > 70)
                .forEach(System.out::println);

        // Task 3 - Uppercase and sort names
        System.out.println("\nSorted student names:");

        Object[] studentArray = students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .toArray();

        System.out.println(Arrays.toString(studentArray));

        // Task 4 - Calculate average grade
        System.out.println("\nAverage grade:");

        double aveGrade = students.stream()
                .mapToDouble(s -> s.getGrade())
                .average()
                .getAsDouble();

        System.out.println(aveGrade);
        // Part 2 - Task 1: Cubed numbers
        System.out.println("\nCubed numbers:");

        IntStream.range(90, 101)
                .map(n -> n * n * n)
                .forEach(System.out::println);

// Part 2 - Task 2: Random numbers
        System.out.println("\nRandom numbers:");

        List<Integer> numList = Stream.generate(Math::random)
                .map(n -> (int) (n * 6))
                .limit(10)
                .collect(Collectors.toList());

        for (int next : numList) {
            System.out.println("Next value is : " + next);
        }

// Part 2 - Task 3: Remove duplicates
        System.out.println("\nRandom numbers without duplicates:");

        List<Integer> uniqueNumbers = Stream.generate(Math::random)
                .map(n -> (int) (n * 6))
                .limit(10)
                .distinct()
                .collect(Collectors.toList());

        for (int next : uniqueNumbers) {
            System.out.println("Next value is : " + next);
        }
    }
}

import java.util.*;
import java.util.stream.Collectors;

class Student {
    private String name;
    private double gpa;
    private String group;

    public Student(String name, double gpa, String group) {
        this.name = name;
        this.gpa = gpa;
        this.group = group;
    }

    public String getName() { return name; }
    public double getGpa() { return gpa; }
    public String getGroup() { return group; }

    @Override
    public String toString() {
        return String.format("%s (GPA: %.2f, группа %s)", name, gpa, group);
    }
}

public class Main {
    public static void main(String[] args) {
        // Подготовка данных
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 2, 8, 4);
        List<String> strings = Arrays.asList("яблоко", "банан", "апельсин", "дыня", "арбуз");
        List<Student> students = Arrays.asList(
                new Student("Бек", 3.8, "A"), new Student("Марс", 3.2, "B"),
                new Student("Тоша", 3.9, "A"), new Student("Андрей", 3.5, "C"),
                new Student("Бяша", 4.0, "B"), new Student("Макс", 3.1, "A"),
                new Student("Зыял", 3.7, "C"), new Student("Иван", 2.9, "B")
        );

        System.out.println("=== ВСЕ ЗАДАНИЯ ===\n");

        System.out.println("1. Четные числа: " + filterEvenNumbers(numbers));

        System.out.println("2. Верхний регистр: " + convertToUppercase(strings));

        System.out.println("3. Слов на 'а': " + countStringsStartingWith(strings, 'а'));

        System.out.println("4. По убыванию: " + sortDescending(numbers));

        System.out.println("5. Макс: " + findMax(numbers).orElse(0) +
                ", Мин: " + findMin(numbers).orElse(0));

        System.out.println("6. Уникальные: " + removeDuplicates(numbers));

        System.out.println("7. Объединение: \"" + concatenateStrings(strings) + "\"");

        System.out.println("8. Группировка:");
        groupStudentsByGroup(students).forEach((g, list) ->
                System.out.println("   Группа " + g + ": " + list.size() + " чел."));

        System.out.printf("9. Средний GPA: %.2f\n",
                calculateAverageGpa(students).orElse(0));

        System.out.println("10. Первые 3 с GPA > 3.5:");
        findFirstNStudentsWithGpaAbove(students, 3.5, 3)
                .forEach(s -> System.out.println("    " + s.getName()));

        System.out.println("11. Студентов с GPA > 3.5: " +
                countStudentsWithGpaAbove(students, 3.5));
    }

    // 1
    public static List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream().filter(n -> n % 2 == 0).toList();
    }

    // 2
    public static List<String> convertToUppercase(List<String> strings) {
        return strings.stream().map(String::toUpperCase).toList();
    }

    // 3
    public static int countStringsStartingWith(List<String> strings, char letter) {
        return (int) strings.stream()
                .filter(s -> s.toLowerCase().startsWith(String.valueOf(letter).toLowerCase()))
                .count();
    }

    // 4
    public static List<Integer> sortDescending(List<Integer> numbers) {
        return numbers.stream().sorted(Collections.reverseOrder()).toList();
    }

    // 5
    public static Optional<Integer> findMax(List<Integer> numbers) {
        return numbers.stream().max(Integer::compareTo);
    }
    public static Optional<Integer> findMin(List<Integer> numbers) {
        return numbers.stream().min(Integer::compareTo);
    }

    // 6
    public static <T> List<T> removeDuplicates(List<T> list) {
        return list.stream().distinct().toList();
    }

    // 7
    public static String concatenateStrings(List<String> strings) {
        return strings.stream().collect(Collectors.joining(", "));
    }

    // 8
    public static Map<String, List<Student>> groupStudentsByGroup(List<Student> students) {
        return students.stream().collect(Collectors.groupingBy(Student::getGroup));
    }

    // 9
    public static OptionalDouble calculateAverageGpa(List<Student> students) {
        return students.stream().mapToDouble(Student::getGpa).average();
    }

    // 10
    public static List<Student> findFirstNStudentsWithGpaAbove(List<Student> students,
                                                               double threshold, int limit) {
        return students.stream()
                .filter(s -> s.getGpa() > threshold)
                .limit(limit)
                .toList();
    }

    // 11
    public static long countStudentsWithGpaAbove(List<Student> students, double threshold) {
        return students.stream().filter(s -> s.getGpa() > threshold).count();
    }
}
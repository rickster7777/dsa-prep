import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private int salary;
    private String department;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = "General"; // Default department
    }

    public Employee(int id, String name, int salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }
}
public class Assesment {

    /*
    1. What is the difference between map() and flatMap() in Java Streams?
    Explain with a practical example and tell me when you would use each one.
    Take your time. Answer as if you're sitting in a real technical interview.

    What you got right
    - map() transforms one element into another element.
    - flatMap() is useful when working with nested collections.
    - You correctly identified that flatMap() returns a flattened stream.

    What you can improve
    One important technical detail:
    - map() performs a one-to-one transformation: T → R.
    - flatMap() performs a one-to-many transformation and flattens the resulting streams: T → Stream<R>.
     */

    public static void main(String[] args) {
        // 1. map and flatMap
        List<List<Integer>> numbers = List.of(
        List.of(1, 2),
        List.of(3, 4));

        // Using map
        numbers.stream()
            .map(List::stream)
            .forEach(System.out::println);

        // Using flatMap
        numbers.stream()
           .flatMap(List::stream)
           .forEach(System.out::println);


        /*
        Question 2: highest paid Employee
        1. What happens if two employees have the same salary?
        2. How would you handle duplicate salaries?
        3. Can you solve it without sorting?
        */
        List<Employee> employees = List.of(
            new Employee(1, "Ravi", 50000),
            new Employee(2, "Amit", 70000),
            new Employee(3, "Rahul", 40000),
            new Employee(4, "Neha", 90000),
            new Employee(5, "Priya", 60000));


        Optional<Integer> secondHighestSalary =
            employees.stream()
            .map(Employee::getSalary)
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst();


        /*
        Question 3:
        Can you find the second-highest distinct salary without using sorted()?
        Try solving it using Java Streams and max().
        Hint: Think about finding the maximum salary first, then excluding it.
        */
            Optional<Integer> highestSalary = employees.stream()
            .map(Employee::getSalary)
            .max(Integer::compareTo);

            Optional<Integer> secondHighest = employees.stream()
                .map(Employee::getSalary)
                .filter(salary -> !highestSalary
                    .map(salary::equals)
                    .orElse(false))
               .max(Integer::compareTo);



            // Question 4
            List<String> names = List.of(
                "Java", "Spring", "Java",
                "Hibernate", "Spring", "Java");

                /*
                1. How would you find the most frequently occurring name in the list ?

                Small syntax correction
                You wrote:
                Function::Identity
                The correct method reference is Function.identity().
                */
                Map<String, Long> frequencyMap = names.stream()
                    .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                    ));

            String str = "Java";

            Map<Character, Long> result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()
                ));

            System.out.println(result);
        // Output: {a=2, v=1, J=1} (order may vary).

        /*
            Interviewer follow-up
        What's the difference between these two?
        Collectors.groupingBy(
            Function.identity(),
            Collectors.counting()
        );


        And
        Collectors.toMap(
            Function.identity(),
            name -> 1L,
            Long::sum
        );


        Question 5:
        1. Do both produce the same result?
        2. Which one would you prefer for counting frequency?
        3. What happens if duplicate keys occur in toMap() without a merge function?

        Answer these three points.
        1. Do both produce the same result?
        Correct
        Yes. Both produce a Map<String, Long> containing the frequency of each word.

        2. Which approach would you prefer?
        Correct
        groupingBy() with counting() is generally more readable and expressive for frequency counting.
        Collectors.groupingBy(
            Function.identity(),
            Collectors.counting()
        );
        3. What happens without a merge function?
        Correct
        It throws an IllegalStateException when duplicate keys are encountered.
    */


    // Question 6:
    // Highest-paid employee in each department

    Map<String, Optional<Employee>> result1 =
            employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.maxBy(
                        Comparator.comparingInt(Employee::getSalary)
                    )
                ));

        // Iterate through the result and print employee details.
        result1.forEach((department, optionalEmployee) -> {

            Employee employee = optionalEmployee.get();

            System.out.println(
                department + " -> " +
                employee.getName() + " (" +
                employee.getSalary() + ")"
            );
        });

    /*
      Question 7:
      INTERVIEW POINTS:
        1. Both are terminal operations.
        2. findFirst() respects encounter order.
        3. findAny() can return any matching element.
        4. findFirst() preserves encounter order even in parallel streams.
        5. Use findAny() when the actual order does not matter.
      */
        List<Integer> nums =
            Arrays.asList(10, 20, 30, 40, 50);
        // findFirst() returns the first element
        // according to encounter order.
        Optional<Integer> first = nums.stream().findFirst();

        // findAny() returns any matching element.
        // It does not guarantee encounter order.
        Optional<Integer> any = nums.stream().findAny();


        // Question 8:
        Optional<String> name = Optional.of("Rishav");

        // orElse() uses eager evaluation.
        // getDefaultName() executes even when Optional has a value.
        String result12 = name.orElse(getDefaultName());

        System.out.println("orElse result: " + result12);

        // orElseGet() uses lazy evaluation.
        // Supplier executes only when Optional is empty.
        String result2 = name.orElseGet(
            () -> getDefaultName()
        );

        System.out.println("orElseGet result: " + result2);

        // Question 9.
        // using reduce
        int sumUsingReduce = nums.stream()
            .reduce(0, Integer::sum);

        System.out.println("Sum using reduce: "
            + sumUsingReduce);

        // =====================================
        // PART 2: Using collect() to calculate sum
        // =====================================

        // summingInt() collects integer values
        // and calculates their total.
        int sumUsingCollect = nums.stream()
            .collect(Collectors.summingInt(
            Integer::intValue));

        System.out.println("Sum using collect: " + sumUsingCollect);

        // Supplier: creates a new ArrayList.
        // Accumulator: adds each element to the list.
        // Combiner: merges two lists in parallel processing.
        List<Integer> collectedList = nums.stream()
            .collect(
                ArrayList::new,
                ArrayList::add,
                ArrayList::addAll
            );
        System.out.println("Collected List: " + collectedList);
    }

    private static String getDefaultName() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}

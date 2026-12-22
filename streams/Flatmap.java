/*
In Java Streams, flatMap() is used to transform each element into a stream and then flatten all those streams into a single stream.

In simple words:
- map() → One input produces one output.
- flatMap() → One input can produce multiple outputs, and all outputs are combined into one stream.

"I use map() when I want to transform each element into another element. I use flatMap() when each element produces a collection or 
stream of elements and I want to combine all of them into a single stream."
*/

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Real-world booking application
// Imagine you are developing a booking application.
// Each customer can have multiple bookings, and each booking can contain
// multiple services.
// You have these classes:
class Customer {
    private String name;
    private List<Booking> bookings;

    Customer(String name, List<Booking> bookings) {
        this.name = name;
        this.bookings = bookings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}

class Booking {
    private Long bookingId;
    private List<String> services;

    Booking(long bookingId, List<String> services) {
        this.bookingId = bookingId;
        this.services = services;
    }

    public List<String> getServices() {
        return services;
    }
}

// : flatMap() with Optional
// Suppose you have this class:
class User {

    
    private String name;
    private Optional<String> email;

    User(String name, Optional<String> email) {
        this.name = name;
        this.email = email;
    }
    public Optional<String> getEmail() {
        return email;
    }
}


public class Flatmap {

    public static void main(String[] args) {
        // Example 1: Using flatMap to flatten a list of lists
        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("a", "b"),
                Arrays.asList("c", "d"),
                Arrays.asList("e", "f"));

        List<String> flattenedList = listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println(flattenedList); // Output: [a, b, c, d, e, f]

        // Example 2: Using flatMap to process a stream of strings
        List<String> words = Arrays.asList("hello", "world");

        List<Character> characters = words.stream()
                .flatMap(word -> word.chars().mapToObj(c -> (char) c))
                .collect(Collectors.toList());

        System.out.println(characters); // Output: [h, e, l, l, o, w, o, r, l, d]

        // Example 3: Using flatMap to process a stream of sentences into words

        List<String> sentences = List.of(
                "Java is powerful",
                "Streams are useful");

        List<String> words1 = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .toList();

        System.out.println(words1);

        // [Java, is, powerful, Streams, are, useful]

        List<List<Integer>> numbers = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9));

        List<Stream<Integer>> result = numbers.stream()
                .map(List::stream)
                .toList();

        /*
         * output:
         * [Stream(1, 2, 3),
         * Stream(4, 5, 6),
         * Stream(7, 8, 9)]
         */

        List<Integer> flattenedResult = numbers.stream()
                .flatMap(List::stream)
                .toList();
        /*
         * output: [1, 2, 3, 4, 5, 6, 7, 8, 9]
         */

        // usage of flatmap with the classes defined above
        Booking booking1 = new Booking(101, List.of("Cab", "Beer"));
        Booking booking2 = new Booking(102, List.of("Hotel", "Food")); // Assume this booking has services
        Booking booking3 = new Booking(103, List.of("Flight", "Luggage")); // Assume this booking has services


        List<Customer> customers = List.of(
                new Customer("John Doe", List.of(booking1, booking3)), // Assume these customers have bookings and services
                new Customer("Jane Smith", List.of(booking2)) // Assume this customer has bookings and services
        );
        
        // Using flatMap to get all services from all customers in a single list
        List<Booking> bookingStream = customers.stream()
                .flatMap(customer -> customer.getBookings().stream())
                .toList();
        System.out.println(bookingStream); // Output: [Booking@..., Booking@..., Booking@...]

        List<String> allServices = customers.stream()
                .flatMap(customer -> customer.getBookings().stream())
                .flatMap(booking -> booking.getServices().stream())
                .toList();
        // Output: [Cab, Beer, Flight, Luggage, Hotel, Food]
        System.out.println(allServices);
    

    List<User> users = List.of(
        new User("John", Optional.of("john@gmail.com")),
        new User("Alice", Optional.empty()),
        new User("Bob", Optional.of("bob@gmail.com"))
    );
    // your code
    // users.stream()
    // .flatMap(List::stream)
    // .flatMap(e -> e.getEmail().stream());

    List<String> userEmails = users.stream()
    .flatMap(e -> e.getEmail().stream())
    .toList();

    System.out.println(userEmails); // Output: [john@gmail.com, bob@gmail.com]
    }
}

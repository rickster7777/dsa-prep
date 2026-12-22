import java.util.Optional;

/**
 * JAVA OPTIONAL — ONE-FILE NOTES
 *
 * Purpose:
 * - Understand what Optional is and why it is useful.
 * - Learn common Optional methods and their use cases.
 * - Understand Optional.map() vs Optional.flatMap().
 * - See practical examples similar to a Spring Boot application.
 *
 * Run:
 * javac OptionalNotes.java
 * java OptionalNotes
 *
 * Requires Java 8+.
 */
public class OptionalNotes {

    public static void main(String[] args) {
        whyOptionalIsUseful();
        creatingOptionals();
        commonOptionalMethods();
        optionalMapVsFlatMap();
        bookingApplicationExample();
    }

    // ---------------------------------------------------------------------
    // 1. WHY DO WE NEED OPTIONAL?
    // ---------------------------------------------------------------------
    //
    // A method may not always find or return a value.
    //
    // Without Optional, a method might return null:
    //
    // User user = findUser(id);
    // return user.getEmail(); // May throw NullPointerException
    //
    // With Optional, the return type makes the possibility of no result
    // explicit:
    //
    // Optional<User> findUser(id);
    //
    // The caller can handle both cases: value present or value absent.
    //
    // Use Optional mainly as a return type when a result may legitimately
    // be missing, for example, finding a user or booking by ID.
    //
    // Optional is not a replacement for every null in Java. Avoid routinely
    // using it for entity fields, DTO fields, method parameters, or every
    // local variable. Follow your project's conventions.

    private static void whyOptionalIsUseful() {
        System.out.println("\n=== 1. WHY OPTIONAL? ===");

        String databaseEmail = null;

        // Convert a possibly-null value into an Optional.
        Optional<String> email = Optional.ofNullable(databaseEmail);

        // Handle the missing value safely.
        String result = email.orElse("Email not available");

        System.out.println(result);
    }

    // ---------------------------------------------------------------------
    // 2. CREATING OPTIONAL OBJECTS
    // ---------------------------------------------------------------------

    private static void creatingOptionals() {
        System.out.println("\n=== 2. CREATING OPTIONALS ===");

        // Optional.of(value):
        // Use only when you are certain the value is NOT null.
        // Passing null throws NullPointerException.
        Optional<String> present = Optional.of("john@example.com");

        // Optional.ofNullable(value):
        // Use when the value might be null.
        // A null input becomes Optional.empty().
        Optional<String> possiblyMissing = Optional.ofNullable(null);

        // Optional.empty():
        // Explicitly create an Optional with no value.
        Optional<String> empty = Optional.empty();

        System.out.println("Present: " + present);
        System.out.println("Possibly missing: " + possiblyMissing);
        System.out.println("Empty: " + empty);
    }

    // ---------------------------------------------------------------------
    // 3. COMMON OPTIONAL METHODS
    // ---------------------------------------------------------------------

    private static void commonOptionalMethods() {
        System.out.println("\n=== 3. COMMON OPTIONAL METHODS ===");

        Optional<String> email = Optional.of("john@example.com");
        Optional<String> missingEmail = Optional.empty();

        // isPresent(): returns true if a value exists.
        System.out.println("Email exists? " + email.isPresent());

        // isEmpty(): returns true if no value exists (Java 11+).
        System.out.println("Email missing? " + missingEmail.isEmpty());

        // ifPresent(): execute code only when a value exists.
        email.ifPresent(value -> System.out.println("Email: " + value));

        // orElse(): return the value, otherwise use the fallback.
        // Important: the fallback expression is evaluated eagerly.
        String email1 = email.orElse("guest@example.com");
        System.out.println("orElse: " + email1);

        // orElseGet(): return the value, otherwise lazily call the Supplier.
        // The Supplier runs only when the Optional is empty.
        String email2 = missingEmail.orElseGet(
                () -> generateDefaultEmail());
        System.out.println("orElseGet: " + email2);

        // orElseThrow(): return the value, otherwise throw an exception.
        try {
            String email3 = missingEmail.orElseThrow(
                    () -> new IllegalStateException("Email not found"));
            System.out.println(email3);
        } catch (IllegalStateException exception) {
            System.out.println("Expected example: " + exception.getMessage());
        }

        // filter(): keep the value only if it matches the condition.
        Optional<String> companyEmail = email.filter(
                value -> value.endsWith("@example.com"));
        System.out.println("Company email present? "
                + companyEmail.isPresent());

        // get(): extracts the value, but throws NoSuchElementException
        // when empty. Avoid using get() without checking presence first.
    }

    private static String generateDefaultEmail() {
        System.out.println("Generating fallback email...");
        return "generated@example.com";
    }

    // ---------------------------------------------------------------------
    // 4. OPTIONAL map() VS flatMap()
    // ---------------------------------------------------------------------
    //
    // map():
    // Use when the function returns a normal value.
    // Optional<User> -> Optional<String>
    //
    // flatMap():
    // Use when the function already returns an Optional.
    // It avoids Optional<Optional<String>>.
    //
    // Remember:
    // map() = transform the contained value
    // flatMap() = transform + flatten one Optional level

    private static void optionalMapVsFlatMap() {
        System.out.println("\n=== 4. OPTIONAL map() VS flatMap() ===");

        Optional<User> user = Optional.of(
                new User("John", "john@example.com"));

        // getName() returns String, so use map().
        Optional<String> name = user.map(User::getName);
        System.out.println("Name: " + name.orElse("Unknown"));

        // method

        Optional<User> user1 = Optional.of(
                new User("Jon", null));

        Optional<String> nameMethod = user1.map(User::getName);
        System.out.println("Name: " + nameMethod.orElse(getDefaultName()));

        Optional<String> emailMethod = user1.flatMap(User::getOptionalEmail);
        System.out.println("Email: " + emailMethod.orElse(getDefaultName()));

        Optional<String> emailMethod1 = user1.flatMap(User::getOptionalEmail);
        System.out.println("emailMethod1 : " + emailMethod1.orElseGet(() -> getDefaultName()));
        // getOptionalEmail() returns Optional<String>, so use flatMap().
        Optional<String> email = user.flatMap(User::getOptionalEmail);
        System.out.println("Email: " + email.orElse("No email"));

        //MYQ-  still cant get in which case it'' make difference explain with example ?
        // In your file, getDefaultName() just returns "rishav" and has no visible side
        // effect, so both versions
        // print the same name. The difference is whether the fallback method runs.

        Optional<String> namefallback = Optional.of("John");

        System.out.println(namefallback.orElse(fallback()));
        // Prints: Fallback was computed
        // John

        System.out.println(namefallback.orElseGet(() -> fallback()));
        // Prints: John

        // If we use map() with a method that returns Optional,
        // the result becomes Optional<Optional<String>>.
        Optional<Optional<String>> nestedEmail = user.map(User::getOptionalEmail);

        System.out.println("Nested Optional from map(): " + nestedEmail);

        // flatMap() avoids that nested Optional structure.
    }

    // ---------------------------------------------------------------------
    // 5. REAL-WORLD SPRING BOOT / BOOKING APPLICATION EXAMPLE
    // ---------------------------------------------------------------------
    //
    // Spring Data JPA's findById() commonly returns Optional<T>.
    //
    // Example repository method:
    //
    // Optional<Booking> findById(Long id);
    //
    // This means the booking may exist or may not exist.
    //
    // In a service:
    //
    // public BookingResponse getBooking(Long id) {
    // Booking booking = bookingRepository.findById(id)
    // .orElseThrow(() ->
    // new BookingNotFoundException("Booking not found"));
    //
    // return new BookingResponse(booking);
    // }
    //
    // If the booking exists, it is returned.
    // If it does not exist, a meaningful exception is thrown.
    //
    // This example below simulates the same behaviour without Spring.

    private static void bookingApplicationExample() {
        System.out.println("\n=== 5. BOOKING APPLICATION EXAMPLE ===");

        Optional<Booking> foundBooking = findBookingById(101L);

        Booking booking = foundBooking.orElseThrow(
                () -> new IllegalArgumentException("Booking not found"));

        System.out.println("Found booking: " + booking.getDescription());

        Optional<Booking> missingBooking = findBookingById(999L);

        String description = missingBooking
                .map(Booking::getDescription)
                .orElse("Booking does not exist");

        System.out.println(description);
    }

    private static Optional<Booking> findBookingById(long id) {
        if (id == 101L) {
            return Optional.of(new Booking(101L, "Hotel reservation"));
        }

        return Optional.empty();
    }

    public static String getDefaultName() {
        return "rishav";
    }

    static String fallback() {
        System.out.println("Fallback was computed");
        return "Unknown";
    }

    // ---------------------------------------------------------------------
    // 6. QUICK INTERVIEW REVISION
    // ---------------------------------------------------------------------
    //
    // What is Optional?
    // A container that represents a value that may or may not be present.
    //
    // Why use it?
    // It makes absence explicit in a method's return type and encourages
    // callers to handle missing results.
    //
    // of(value):
    // Creates a present Optional; throws if value is null.
    //
    // ofNullable(value):
    // Creates a present Optional or an empty Optional if value is null.
    //
    // empty():
    // Creates an empty Optional.
    //
    // isPresent() / isEmpty():
    // Check whether a value exists / does not exist.
    //
    // ifPresent():
    // Run an action only when a value exists.
    //
    // orElse():
    // Return the value or a fallback value (fallback is eager).
    //
    // orElseGet():
    // Return the value or lazily calculate a fallback.
    //
    // orElseThrow():
    // Return the value or throw an exception.
    //
    // filter():
    // Keep the value only when a condition matches.
    //
    // map():
    // Transform the value when the mapper returns a normal value.
    //
    // flatMap():
    // Transform when the mapper returns another Optional; avoid nesting.
    //
    // Interview answer:
    // "Optional represents a value that may be absent. I use it mainly
    // as a method return type when no result is a valid possibility.
    // It makes callers handle the missing-value case explicitly.
    // I use map() for transformations returning a normal value and
    // flatMap() when the transformation itself returns an Optional."

    // ---------------------------------------------------------------------
    // SIMPLE MODEL CLASSES FOR THE EXAMPLES
    // ---------------------------------------------------------------------

    static class User {
        private final String name;
        private final String email; // Nullable here only to demonstrate Optional.

        User(String name, String email) {
            this.name = name;
            this.email = email;
        }

        String getName() {
            return name;
        }

        Optional<String> getOptionalEmail() {
            return Optional.ofNullable(email);
        }
    }

    static class Booking {
        private final long id;
        private final String description;

        Booking(long id, String description) {
            this.id = id;
            this.description = description;
        }

        long getId() {
            return id;
        }

        String getDescription() {
            return description;
        }
    }
}

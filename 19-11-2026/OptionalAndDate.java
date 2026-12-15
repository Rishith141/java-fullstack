import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class OptionalAndDate {

    static Optional<String> getEmail(String user) {
        if ("admin".equals(user)) {
            return Optional.of("admin@example.com");
        }
        return Optional.empty();
    }

    public static void main(String[] args) {

        Optional<String> opt1 = getEmail("admin");
        Optional<String> opt2 = getEmail("guest");

        System.out.println(opt1.map(String::toUpperCase).orElse("N/A"));
        System.out.println(opt2.orElse("No email"));
        System.out.println(opt2.orElseGet(() -> "generated@example.com"));

        opt1.filter(e -> e.contains("@"))
                .ifPresent(System.out::println);


        LocalDate today = LocalDate.now();
        LocalDate startDate = LocalDate.of(2026, 1, 15);
        Period diff = Period.between(startDate, today);
        System.out.println("Months: " + diff.getMonths() + ", Days: " + diff.getDays());


        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("Formatted: " + now.format(formatter));
    }
}

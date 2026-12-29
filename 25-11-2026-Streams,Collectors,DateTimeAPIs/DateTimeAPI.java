
import java.time.*;
import java.time.format.*;
import java.util.Locale;
import java.time.temporal.ChronoUnit;

public class DateTimeAPI {

    public static void main(String[] args) {

        localDateMethods();
        localTimeMethods();
        localDateTimeMethods();
        zonedDateTimeMethods();
        periodMethods();
        durationMethods();
        dateTimeFormatterMethods();
    }

    // =====================================
    // 1. LOCALDATE METHODS
    // =====================================

    static void localDateMethods() {

        System.out.println("\n===== LOCALDATE =====");

        LocalDate date = LocalDate.now();
        LocalDate custom = LocalDate.of(2025, 5, 15);
        LocalDate parsed = LocalDate.parse("2024-10-20");

        System.out.println("Current Date: " + date);
        System.out.println("Custom Date: " + custom);
        System.out.println("Parsed Date: " + parsed);

        // Getting date details
        System.out.println("Year: " + date.getYear());
        System.out.println("Month: " + date.getMonth());
        System.out.println("Month Value: " + date.getMonthValue());
        System.out.println("Day: " + date.getDayOfMonth());
        System.out.println("Day of Week: " + date.getDayOfWeek());
        System.out.println("Day of Year: " + date.getDayOfYear());

        // Date information
        System.out.println("Leap Year: " + date.isLeapYear());
        System.out.println("Length of Month: " + date.lengthOfMonth());
        System.out.println("Length of Year: " + date.lengthOfYear());

        // Adding dates
        System.out.println("Plus Days: " + date.plusDays(10));
        System.out.println("Plus Weeks: " + date.plusWeeks(2));
        System.out.println("Plus Months: " + date.plusMonths(3));
        System.out.println("Plus Years: " + date.plusYears(1));

        // Subtracting dates
        System.out.println("Minus Days: " + date.minusDays(5));
        System.out.println("Minus Weeks: " + date.minusWeeks(1));
        System.out.println("Minus Months: " + date.minusMonths(2));
        System.out.println("Minus Years: " + date.minusYears(1));

        // Modifying date
        System.out.println("With Year: " + date.withYear(2027));
        System.out.println("With Month: " + date.withMonth(1));
        System.out.println("With Day: " + date.withDayOfMonth(1));

        // Comparing dates
        System.out.println("Is Before: " + custom.isBefore(date));
        System.out.println("Is After: " + custom.isAfter(date));
        System.out.println("Is Equal: " + custom.isEqual(date));

        // Other methods
        System.out.println("Start of Day: " + date.atStartOfDay());
        System.out.println("At Time: " + date.atTime(10, 30));
        System.out.println("Formatted: " +
            date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
    }

    // =====================================
    // 2. LOCALTIME METHODS
    // =====================================

    static void localTimeMethods() {

        System.out.println("\n===== LOCALTIME =====");

        LocalTime time = LocalTime.now();
        LocalTime custom = LocalTime.of(10, 30, 45);
        LocalTime parsed = LocalTime.parse("15:45:30");

        System.out.println("Current Time: " + time);
        System.out.println("Custom Time: " + custom);
        System.out.println("Parsed Time: " + parsed);

        // Getting time details
        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());
        System.out.println("Nano: " + time.getNano());

        // Adding time
        System.out.println("Plus Hours: " + time.plusHours(2));
        System.out.println("Plus Minutes: " + time.plusMinutes(30));
        System.out.println("Plus Seconds: " + time.plusSeconds(20));
        System.out.println("Plus Nanos: " + time.plusNanos(1000));

        // Subtracting time
        System.out.println("Minus Hours: " + time.minusHours(1));
        System.out.println("Minus Minutes: " + time.minusMinutes(10));
        System.out.println("Minus Seconds: " + time.minusSeconds(5));

        // Modifying time
        System.out.println("With Hour: " + time.withHour(12));
        System.out.println("With Minute: " + time.withMinute(30));
        System.out.println("With Second: " + time.withSecond(0));
        System.out.println("With Nano: " + time.withNano(0));

        // Comparing time
        System.out.println("Is Before: " + custom.isBefore(time));
        System.out.println("Is After: " + custom.isAfter(time));
        System.out.println("Is Equal: " + custom.equals(time));

        // Other methods
        System.out.println("Second of Day: " + time.toSecondOfDay());
        System.out.println("Nano of Day: " + time.toNanoOfDay());
        System.out.println("Truncated to Minutes: " +
            time.truncatedTo(ChronoUnit.MINUTES));

        System.out.println("At Date: " +
            time.atDate(LocalDate.now()));

        System.out.println("Formatted: " +
            time.format(DateTimeFormatter.ofPattern("hh:mm:ss a")));
    }

    // =====================================
    // 3. LOCALDATETIME METHODS
    // =====================================

    static void localDateTimeMethods() {

        System.out.println("\n===== LOCALDATETIME =====");

        LocalDateTime dt = LocalDateTime.now();

        LocalDateTime custom =
            LocalDateTime.of(2025, 5, 15, 10, 30, 45);

        LocalDateTime parsed =
            LocalDateTime.parse("2025-10-20T15:30:00");

        System.out.println("Current: " + dt);
        System.out.println("Custom: " + custom);
        System.out.println("Parsed: " + parsed);

        // Getting values
        System.out.println("Year: " + dt.getYear());
        System.out.println("Month: " + dt.getMonth());
        System.out.println("Day: " + dt.getDayOfMonth());
        System.out.println("Hour: " + dt.getHour());
        System.out.println("Minute: " + dt.getMinute());
        System.out.println("Second: " + dt.getSecond());
        System.out.println("Day of Week: " + dt.getDayOfWeek());

        // Extracting date and time
        System.out.println("Local Date: " + dt.toLocalDate());
        System.out.println("Local Time: " + dt.toLocalTime());

        // Adding
        System.out.println("Plus Days: " + dt.plusDays(5));
        System.out.println("Plus Months: " + dt.plusMonths(2));
        System.out.println("Plus Years: " + dt.plusYears(1));
        System.out.println("Plus Hours: " + dt.plusHours(3));
        System.out.println("Plus Minutes: " + dt.plusMinutes(20));

        // Subtracting
        System.out.println("Minus Days: " + dt.minusDays(5));
        System.out.println("Minus Months: " + dt.minusMonths(1));
        System.out.println("Minus Hours: " + dt.minusHours(2));

        // Modifying
        System.out.println("With Year: " + dt.withYear(2027));
        System.out.println("With Month: " + dt.withMonth(12));
        System.out.println("With Day: " + dt.withDayOfMonth(1));
        System.out.println("With Hour: " + dt.withHour(9));

        // Comparing
        System.out.println("Is Before: " + custom.isBefore(dt));
        System.out.println("Is After: " + custom.isAfter(dt));
        System.out.println("Is Equal: " + custom.isEqual(dt));

        // Converting to timezone
        System.out.println("At Zone: " +
            dt.atZone(ZoneId.of("Asia/Kolkata")));

        System.out.println("Formatted: " +
            dt.format(DateTimeFormatter.ofPattern(
                "dd-MM-yyyy hh:mm:ss a")));
    }

    // =====================================
    // 4. ZONEDDATETIME METHODS
    // =====================================

    static void zonedDateTimeMethods() {

        System.out.println("\n===== ZONEDDATETIME =====");

        ZonedDateTime india =
            ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime london =
            ZonedDateTime.now(ZoneId.of("Europe/London"));

        System.out.println("India: " + india);
        System.out.println("London: " + london);

        // Creating custom zoned date time
        ZonedDateTime custom = ZonedDateTime.of(
            2025, 5, 15, 10, 30, 0, 0,
            ZoneId.of("Asia/Kolkata")
        );

        System.out.println("Custom: " + custom);

        // Getting details
        System.out.println("Date: " + india.toLocalDate());
        System.out.println("Time: " + india.toLocalTime());
        System.out.println("Zone: " + india.getZone());
        System.out.println("Offset: " + india.getOffset());
        System.out.println("Year: " + india.getYear());
        System.out.println("Month: " + india.getMonth());
        System.out.println("Day: " + india.getDayOfMonth());

        // Changing timezone
        System.out.println("Same Instant in London: " +
            india.withZoneSameInstant(
                ZoneId.of("Europe/London")));

        System.out.println("Same Local Time in London: " +
            india.withZoneSameLocal(
                ZoneId.of("Europe/London")));

        // Adding
        System.out.println("Plus Days: " + india.plusDays(5));
        System.out.println("Plus Months: " + india.plusMonths(2));
        System.out.println("Plus Hours: " + india.plusHours(3));

        // Subtracting
        System.out.println("Minus Days: " + india.minusDays(2));
        System.out.println("Minus Hours: " + india.minusHours(1));

        // Comparing
        System.out.println("Is Before: " + custom.isBefore(india));
        System.out.println("Is After: " + custom.isAfter(india));
        System.out.println("Is Equal: " + custom.isEqual(india));

        System.out.println("Formatted: " +
            india.format(DateTimeFormatter.ofPattern(
                "dd-MM-yyyy HH:mm:ss z")));
    }

    // =====================================
    // 5. PERIOD METHODS
    // =====================================

    static void periodMethods() {

        System.out.println("\n===== PERIOD =====");

        LocalDate start = LocalDate.of(2020, 1, 10);
        LocalDate end = LocalDate.of(2025, 5, 20);

        Period p = Period.between(start, end);

        System.out.println("Period: " + p);

        // Getting values
        System.out.println("Years: " + p.getYears());
        System.out.println("Months: " + p.getMonths());
        System.out.println("Days: " + p.getDays());
        System.out.println("Total Months: " + p.toTotalMonths());

        // Creating Period
        System.out.println("Of Years: " + Period.ofYears(2));
        System.out.println("Of Months: " + Period.ofMonths(6));
        System.out.println("Of Weeks: " + Period.ofWeeks(3));
        System.out.println("Of Days: " + Period.ofDays(10));

        // Parsing
        System.out.println("Parsed: " + Period.parse("P2Y3M10D"));

        // Adding and subtracting
        System.out.println("Plus: " +
            p.plus(Period.ofDays(5)));

        System.out.println("Minus: " +
            p.minus(Period.ofMonths(2)));

        // Other methods
        System.out.println("Normalized: " + p.normalized());
        System.out.println("Is Zero: " + p.isZero());
        System.out.println("Is Negative: " + p.isNegative());
        System.out.println("Multiplied: " + p.multipliedBy(2));
        System.out.println("Negated: " + p.negated());

        // Applying period to date
        System.out.println("Date After Period: " +
            start.plus(p));
    }

    // =====================================
    // 6. DURATION METHODS
    // =====================================

    static void durationMethods() {

        System.out.println("\n===== DURATION =====");

        LocalTime start = LocalTime.of(10, 30);
        LocalTime end = LocalTime.of(15, 45);

        Duration d = Duration.between(start, end);

        System.out.println("Duration: " + d);

        // Getting values
        System.out.println("Days: " + d.toDays());
        System.out.println("Hours: " + d.toHours());
        System.out.println("Minutes: " + d.toMinutes());
        System.out.println("Seconds: " + d.toSeconds());
        System.out.println("Millis: " + d.toMillis());
        System.out.println("Nanos: " + d.toNanos());

        // Creating Duration
        System.out.println("Of Days: " + Duration.ofDays(2));
        System.out.println("Of Hours: " + Duration.ofHours(5));
        System.out.println("Of Minutes: " + Duration.ofMinutes(30));
        System.out.println("Of Seconds: " + Duration.ofSeconds(60));

        // Parsing
        System.out.println("Parsed: " + Duration.parse("PT2H30M"));

        // Adding and subtracting
        System.out.println("Plus: " +
            d.plusHours(2));

        System.out.println("Minus: " +
            d.minusMinutes(30));

        // Other methods
        System.out.println("Abs: " + d.abs());
        System.out.println("Negated: " + d.negated());
        System.out.println("Is Zero: " + d.isZero());
        System.out.println("Is Negative: " + d.isNegative());
        System.out.println("Multiplied: " + d.multipliedBy(2));
        System.out.println("Divided: " + d.dividedBy(2));

        // Applying duration to time
        System.out.println("Time After Duration: " +
            start.plus(d));
    }

    // =====================================
    // 7. DATETIMEFORMATTER METHODS
    // =====================================

    static void dateTimeFormatterMethods() {

        System.out.println("\n===== DATETIMEFORMATTER =====");

        LocalDateTime dt = LocalDateTime.of(
            2025, 11, 25, 14, 30, 45
        );

        // Different formats
        DateTimeFormatter f1 =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        DateTimeFormatter f2 =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter f3 =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        DateTimeFormatter f4 =
            DateTimeFormatter.ofPattern("hh:mm:ss a");

        DateTimeFormatter f5 =
            DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");

        System.out.println("Format 1: " + dt.format(f1));
        System.out.println("Format 2: " + dt.format(f2));
        System.out.println("Format 3: " + dt.format(f3));
        System.out.println("Format 4: " + dt.format(f4));
        System.out.println("Format 5: " + dt.format(f5));

        // Predefined formatters
        System.out.println("ISO Date: " +
            LocalDate.now().format(DateTimeFormatter.ISO_DATE));

        System.out.println("ISO Time: " +
            LocalTime.now().format(DateTimeFormatter.ISO_TIME));

        System.out.println("ISO DateTime: " +
            dt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        // Parsing formatted date
        String str = "25-11-2025";

        LocalDate parsed = LocalDate.parse(
            str, DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        System.out.println("Parsed Date: " + parsed);

        // Formatting and parsing time
        String timeString = "10:30 PM";

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

        LocalTime parsedTime = LocalTime.parse(timeString, formatter);

        System.out.println("Parsed Time: " + parsedTime);
    }
}

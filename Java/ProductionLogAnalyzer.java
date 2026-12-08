import java.util.*;
import java.util.stream.Collectors;

class LogRecord {
    private String level;
    private String message;
    public LogRecord(String level, String message) {
        this.level = level;
        this.message = message;
    }
    public String getLevel() {
        return level;
    }
    public String getMessage() {
        return message;
    }
}
public class ProductionLogAnalyzer {
    public static void main(String[] args) {
        List<LogRecord> logs = Arrays.asList(
                new LogRecord("INFO", "Application Started"),
                new LogRecord("ERROR", "Database Timeout"),
                new LogRecord("WARN", "High Memory Usage"),
                new LogRecord("ERROR", "Payment Failed"),
                new LogRecord("ERROR", "Database Timeout"),
                new LogRecord("INFO", "User Login Success"),
                new LogRecord("ERROR", "Connection Refused")
        );
        List<String> errorMessages = logs.stream()
                .filter(log -> log.getLevel().equals("ERROR"))
                .map(LogRecord::getMessage)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("----- ERROR MESSAGES -----");
        errorMessages.forEach(System.out::println);
        Map<String, Long> errorSummary = logs.stream()
                .filter(log -> log.getLevel().equals("ERROR"))
                .map(LogRecord::getMessage)
                .map(String::toUpperCase)
                .collect(Collectors.groupingBy(
                        message -> message,
                        Collectors.counting()
                ));
        System.out.println("\n----- ERROR SUMMARY -----");
        errorSummary.forEach((message, count) ->
                System.out.println(message + " : " + count));
    }
}
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.User;

public class SentryLoggingApp {
    public static void main(String[] args) {
        // Initialize Sentry with DSN
        Sentry.init(options -> {
            options.setDsn("http://7d52361030aa1ddbcba2df817330652a@192.168.43.167:9000/5"); // Replace with your Sentry DSN
            options.setEnvironment("production");
            options.setRelease("sentry-logging-app@1.0.0");
            options.setDebug(false);
        });

        // Set user information
        User user = new User();
        user.setId("12345");
        user.setUsername("test-user");
        Sentry.setUser(user);

        try {
            // Simulate some application logic
            processData();
        } catch (Exception e) {
            // Capture exceptions
            Sentry.captureException(e);
        }

        // Log a custom message
        Sentry.captureMessage("Application started successfully", SentryLevel.INFO);

        // Example of adding custom breadcrumbs
        Sentry.addBreadcrumb("User initiated data processing");

        // Simulate an error scenario
        try {
            throw new RuntimeException("Simulated error for testing");
        } catch (RuntimeException e) {
            Sentry.captureException(e);
        }
    }

    private static void processData() {
        // Simulate some processing that might throw an exception
        try {
            String result = null;
            result.length(); // This will throw a NullPointerException
        } catch (NullPointerException e) {
            // Add context to the exception
            Sentry.setTag("module", "data_processing");
            Sentry.setExtra("data_type", "user_input");
            throw e; // Rethrow to be caught in main
        }
    }
}
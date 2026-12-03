package pageObjects;

public final class TestCredentials {
    private static String freshEmail;
    private static final String FRESH_PASSWORD = "TestPass123!";

    private TestCredentials() {
    }

    public static String email() {
        return value("DEMOWEBSHOP_EMAIL");
    }

    public static String password() {
        String configured = value("DEMOWEBSHOP_PASSWORD");
        return configured == null || configured.isBlank() ? FRESH_PASSWORD : configured;
    }

    public static boolean hasConfiguredAccount() {
        String configuredEmail = value("DEMOWEBSHOP_EMAIL");
        String configuredPassword = value("DEMOWEBSHOP_PASSWORD");
        return configuredEmail != null && !configuredEmail.isBlank()
                && configuredPassword != null && !configuredPassword.isBlank();
    }

    public static String createFreshAccount() {
        freshEmail = "qa_" + java.util.UUID.randomUUID().toString().replace("-", "") + "@example.com";
        return freshEmail;
    }

    public static String missingVariables() {
        StringBuilder missing = new StringBuilder();
        if (email() == null || email().isBlank()) {
            missing.append("DEMOWEBSHOP_EMAIL");
        }
        if (password() == null || password().isBlank()) {
            if (missing.length() > 0) {
                missing.append(", ");
            }
            missing.append("DEMOWEBSHOP_PASSWORD");
        }
        return missing.toString();
    }

    private static String value(String name) {
        String result = System.getenv(name);
        if (result == null || result.isBlank()) {
            result = System.getProperty(name);
        }
        if ("DEMOWEBSHOP_EMAIL".equals(name) && (result == null || result.isBlank())) {
            result = freshEmail;
        }
        return result;
    }
}

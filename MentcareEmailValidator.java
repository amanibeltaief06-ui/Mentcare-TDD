public class MentcareEmailValidator {

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        // Reject spaces anywhere in the email address.
        if (email.contains(" ")) {
            return false;
        }

        // There must be exactly one @ symbol.
        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex != email.lastIndexOf('@')) {
            return false;
        }

        // The domain must not be empty and must contain a dot.
        String domain = email.substring(atIndex + 1);
        if (domain.isEmpty() || !domain.contains(".")) {
            return false;
        }

        // The domain must not start or end with a dot.
        if (domain.startsWith(".") || domain.endsWith(".")) {
            return false;
        }

        // The local part must not be empty.
        String localPart = email.substring(0, atIndex);
        return !localPart.isEmpty();
    }
}

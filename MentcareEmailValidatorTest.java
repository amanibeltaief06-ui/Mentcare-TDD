import org.junit.Test;
import static org.junit.Assert.*;

public class MentcareEmailValidatorTest {

    @Test
    public void validEmailShouldReturnTrue() {
        assertTrue(MentcareEmailValidator.isValidEmail("user@example.com"));
    }

    @Test
    public void emailWithoutAtSymbolShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail("userexample.com"));
    }

    @Test
    public void emailWithoutDomainShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail("user@"));
    }

    @Test
    public void emailWithoutLocalPartShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail("@example.com"));
    }

    @Test
    public void domainWithoutDotShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail("user@example"));
    }

    @Test
    public void emailContainingSpacesShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail("user name@example.com"));
    }

    @Test
    public void nullEmailShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail(null));
    }

    @Test
    public void emptyEmailShouldReturnFalse() {
        assertFalse(MentcareEmailValidator.isValidEmail(""));
    }
}

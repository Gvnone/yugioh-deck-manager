package be.kdg.yugioh.domain.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(final String email) {
        super("Email already registered: " + email);
    }
}

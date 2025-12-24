package exception;

public class CheckoutRuleViolationException extends RuntimeException {
    public CheckoutRuleViolationException(String message) {
        super(message);
    }
}

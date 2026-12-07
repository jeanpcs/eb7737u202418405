@Getter
public abstract class DomainException extends RuntimeException {
    private final String messageKey;
    private final transient Object[] args;
    protected DomainException(String messageKey, Object... args) {
        super(messageKey);
        this.messageKey = messageKey;
        this.args = args;
    }
}
public class DomainValidationException extends DomainException {
    public DomainValidationException(String key, Object... args) { super(key, args);
    }
}
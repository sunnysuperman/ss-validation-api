package com.sunnysuperman.validation.api.exception;

public class ValidationsException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final String invalidFieldName;
    private final String invalidMessage;

    public ValidationsException(String msg) {
        super(msg);
        this.invalidFieldName = null;
        this.invalidMessage = msg;
    }

    public ValidationsException(String msg, Throwable t) {
        super(msg, t);
        this.invalidFieldName = null;
        this.invalidMessage = msg;
    }

    public ValidationsException(String invalidFieldName, String invalidMessage) {
        super(invalidFieldName == null || invalidFieldName.isEmpty() ? invalidMessage
                : invalidFieldName + ": " + invalidMessage);
        this.invalidFieldName = invalidFieldName;
        this.invalidMessage = invalidMessage;
    }

    /** @return 违规字段的路径。对象级错误可能没有字段路径。 */
    public String getInvalidFieldName() {
        return invalidFieldName;
    }

    public String getInvalidMessage() {
        return invalidMessage;
    }
}

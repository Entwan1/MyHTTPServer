package src.Exceptions;

public class RequestParamException extends Exception {
    
    public RequestParamException(String parameter, String value) {
        String message = String.format("This HTTP Parameter is not supported : '%s', value '%s'", parameter, value);
        super(message);
    }
}

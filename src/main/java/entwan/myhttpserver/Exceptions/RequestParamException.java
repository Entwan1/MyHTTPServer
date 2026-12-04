package entwan.myhttpserver.Exceptions;

public class RequestParamException extends Exception {
    
    public RequestParamException(String parameter, String value) {
        super(String.format("This HTTP Parameter is not supported : '%s', value '%s'", parameter, value));
    }
}

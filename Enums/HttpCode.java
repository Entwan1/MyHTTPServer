package Enums;

public enum HttpCode {
    c200("200", "OK"),
    c403("403","Forbidden"),
    c404("404", "Not Found");

    private final String code;
    private final String message;

    HttpCode(String code, String message){
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}

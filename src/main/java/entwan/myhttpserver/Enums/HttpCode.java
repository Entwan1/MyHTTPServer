package entwan.myhttpserver.Enums;

public enum HttpCode {
    c200("200", "OK"),
    c400("400", "Bad Request"),
    c403("403","Forbidden"),
    c404("404", "Not Found"),
    c500("500", "Internal Server Error");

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

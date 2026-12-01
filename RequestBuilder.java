import Enums.HttpMethod;
import Models.Request;

public class RequestBuilder {

    private Request request;

    public RequestBuilder() {
        Reset();
    }

    public void Reset(){
        this.request = new Request();
    }

    public RequestBuilder parseRequestType(String to_parse) throws Exception {
        switch (formatInput(to_parse)) {
            case "get":
                this.request.setHttpMethod(HttpMethod.GET);
                break;
            case "post":
                this.request.setHttpMethod(HttpMethod.POST);
                break;
            default:
                throw new Exception("This HTTP Method does not exist : " + to_parse); // Define a request parse error
        }
        return this;
    }

    public RequestBuilder parseFilePath(String to_parse) throws Exception {
        if (to_parse.equals("/")){
            request.setRequestedPath("/index.html");
            return this;
        }
        if (!formatInput(to_parse).matches("/([a-zA-Z0-9._-]+/)*[a-zA-Z0-9_-]+\\.[a-zA-Z0-9]+")){
            throw new Exception("The requested path is malformed : " + to_parse);
        }
        request.setRequestedPath(to_parse);
        return this;
    }

    public RequestBuilder parseHTTPVersion(String version) throws Exception {
        if (!formatInput(version).equals("http/1.1")){
            throw new Exception(String.format("This version %s of HTTP is not supported", formatInput(version)));
        }
        request.setHttpVersion(version);
        return this;
    }

    public void parseConnectionValue(String value_to_parse){
        if (formatInput(value_to_parse).equals("keep-alive")){
            this.request.setIsKeepAlive(true);
        }
    }

    public RequestBuilder parseHTTPParameter(String parameter, String value) throws Exception {
        switch (formatInput(parameter)) {
            case "connection":
                parseConnectionValue(value);
                break;
            default:
                throw new Exception("This HTTP Parameter is not supported : " + parameter); // Define a request parse error
        }
        return this;
    }

    public Request getRequest(){
        return this.request;
    }

    private String formatInput(String input) {
        return input.toLowerCase().strip();
    }
}
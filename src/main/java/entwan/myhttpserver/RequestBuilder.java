package entwan.myhttpserver;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import entwan.myhttpserver.Constants.HeaderConstants;
import entwan.myhttpserver.Enums.FileType;
import entwan.myhttpserver.Enums.HttpMethod;
import entwan.myhttpserver.Exceptions.RequestParamException;
import entwan.myhttpserver.Exceptions.RequestParsingException;
import entwan.myhttpserver.Models.Request;
import entwan.myhttpserver.Service.FileService;

public class RequestBuilder {

    private Request request;

    private static final Logger log =  LoggerFactory.getLogger(FileService.class);

    public RequestBuilder() {
        Reset();
    }

    public void Reset(){
        this.request = new Request();
    }

    public RequestBuilder parseRequestType(String to_parse) throws RequestParsingException {
        switch (formatInput(to_parse)) {
            case "get":
                this.request.setHttpMethod(HttpMethod.GET);
                break;
            case "post":
                this.request.setHttpMethod(HttpMethod.POST);
                break;
            default:
                throw new RequestParsingException("This HTTP Method does not exist : " + to_parse); // Define a request parse error
        }
        return this;
    }

    public RequestBuilder parseFilePath(String to_parse) throws RequestParsingException {
        if (!formatInput(to_parse).matches("^[a-zA-Z0-9/._-]*$")){
            throw new RequestParsingException("The requested path is malformed : " + to_parse);
        }
        request.setRequestedPath(to_parse);
        return this;
    }

    public RequestBuilder parseHTTPVersion(String version) throws RequestParsingException {
        if (!formatInput(version).equals("http/1.1")){
            throw new RequestParsingException(String.format("This version %s of HTTP is not supported", formatInput(version)));
        }
        request.setHttpVersion(version);
        return this;
    }

    private void parseConnectionValue(String value_to_parse){
        if (formatInput(value_to_parse).equals("keep-alive")) {
            this.request.setIsKeepAlive(true);
        }
    }

    private void parseContentType(String value_to_parse) {
        try {
            this.request.setFileType(FileType.getFromType(value_to_parse.split(",")[0]));
            log.info(String.format("Content-type received : %s", value_to_parse.split(",")[0]));
        } 
        catch (IllegalArgumentException exception) {
            log.warn(exception.getMessage());
            this.request.setFileType(null);
        }
    }

    public RequestBuilder parseHTTPParameter(String parameter, String value) throws RequestParamException {
        switch (parameter) {
            case HeaderConstants.Parameter.CONNECTION:
                parseConnectionValue(value);
                break;
            case HeaderConstants.Parameter.ACCEPT:
                parseContentType(value);
            default:
                throw new RequestParamException(parameter, value);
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
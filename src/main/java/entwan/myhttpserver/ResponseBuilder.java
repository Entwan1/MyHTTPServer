package entwan.myhttpserver;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

import entwan.myhttpserver.Constants.HttpConstants;
import entwan.myhttpserver.Enums.HttpCode;
import entwan.myhttpserver.Models.HeaderParam;
import entwan.myhttpserver.Models.Response;

public class ResponseBuilder {

    private final Logger logger;

    private Response response;

    ResponseBuilder(){
        this.logger = Logger.getLogger("app_logger");
        this.response = new Response();
    }

    public ResponseBuilder setHttpCode(HttpCode httpCode){
        this.response.setHttpCode(httpCode);
        return this;
    }

    public ResponseBuilder setParameter(String parameter, String value){
        this.response.addParameter(new HeaderParam(parameter, value));
        return this;
    }

    public ResponseBuilder setResponseBody(String body) {
        String length = String.valueOf(body.getBytes(StandardCharsets.UTF_8).length);
        this.response.setBody(body);
        return this.setParameter(HttpConstants.Header.CONTENT_LENGHT, length);
    }

    public ResponseBuilder setHttpVersion(String version){
        this.response.setHttpVersion(version);
        return this;
    }
    
    public Response getResponse(){
        if (response.getHttpVersion() == null || response.getHttpCode() == null){
            throw new Error("Response incomplete");
        }
        return this.response;
    }
}
package entwan.myhttpserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import entwan.myhttpserver.Constants.HeaderConstants;
import entwan.myhttpserver.Enums.HttpCode;
import entwan.myhttpserver.Models.HeaderParam;
import entwan.myhttpserver.Models.Response;
import entwan.myhttpserver.Service.StreamService;

public class ResponseBuilder {

    private static final Logger log =  LoggerFactory.getLogger(ResponseBuilder.class);

    private Response response;

    private StreamService streamService;

    ResponseBuilder(StreamService streamService){
        reset();
        this.streamService = streamService;
    }

    public void reset(){
        this.response = new Response();
    }

    public ResponseBuilder setHttpCode(HttpCode httpCode){
        this.response.setHttpCode(httpCode);
        return this;
    }

    public ResponseBuilder setParameter(String parameter, String value){
        this.response.addParameter(new HeaderParam(parameter, value));
        if (parameter.equals(HeaderConstants.Parameter.CONNECTION) && value.equals(HeaderConstants.Values.KEEP_ALIVE)){
            this.response.setIsKeepAlive(true);
        }
        return this;
    }

    public ResponseBuilder setResponseBody(String body) {
        byte[] bodyTobytes = streamService.stringToBytes(body);
        String length = Integer.toString(bodyTobytes.length);
        this.response.setBody(bodyTobytes);
        return this.setParameter(HeaderConstants.Parameter.CONTENT_LENGHT, length);
    }

    public ResponseBuilder setHttpVersion(String version){
        this.response.setHttpVersion(version);
        return this;
    }
    
    public Response getResponse(){
        if (response.getHttpVersion() == null || response.getHttpCode() == null){
            log.error("Response incomplete");
            throw new Error();
        }
        return this.response;
    }
}
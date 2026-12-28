package entwan.myhttpserver.Models;
import java.util.ArrayList;

import entwan.myhttpserver.Enums.HttpCode;

public class Response {

    private String httpVersion;
    private HttpCode httpCode;
    private ArrayList<HeaderParam> params;
    private byte[] body;
    private Boolean isKeepAlive = false;
    
    public Response(){
        params = new ArrayList<HeaderParam>();
    }

    public void setHttpVersion(String httpVersion){
        this.httpVersion = httpVersion;
    }

    public void setHttpCode(HttpCode code){
        this.httpCode = code;
    }

    public void setIsKeepAlive(Boolean keepAlive){
        this.isKeepAlive = keepAlive;
    }

    public void addParameter(HeaderParam param){
        params.add(param);
    }

    public void setBody(byte[] body){
        this.body = body;
    }

    public String getHttpVersion(){
        return this.httpVersion;
    }

    public HttpCode getHttpCode(){
        return this.httpCode;
    }

    public Boolean isKeepAlive(){
        return this.isKeepAlive;
    }

    public byte[] getBody(){
        return body;
    }

    public String getHeader() {
        String firstLine = String.format("%s %s %s\r\n", this.httpVersion, this.httpCode.getCode(), this.httpCode.getMessage());
        String paramsToString = "";

        for (HeaderParam parameter : params) {
            paramsToString = String.format("%s\r\n%s", paramsToString, parameter.toString());
        }
        paramsToString = String.format("%s\r\n\r\n",paramsToString);
        
        String response = String.format("%s %s", firstLine, paramsToString);

        return response;
    }
}

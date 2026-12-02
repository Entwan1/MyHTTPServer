package src.Models;

import java.util.List;

import src.Enums.HttpCode;

import java.util.ArrayList;
import java.util.Collections;

public class Response {

    private String httpVersion;
    private HttpCode httpCode;
    private ArrayList<HeaderParam> params;
    private String body = "";
    
    public Response(){
        params = new ArrayList<HeaderParam>();
    }

    public void setHttpVersion(String httpVersion){
        this.httpVersion = httpVersion;
    }

    public void setHttpCode(HttpCode code){
        this.httpCode = code;
    }

    public void addParameter(HeaderParam param){
        params.add(param);
    }

    public void setBody(String body){
        this.body = body;
    }

    public String getHttpVersion(){
        return this.httpVersion;
    }

    public HttpCode getHttpCode(){
        return this.httpCode;
    }

    @Override
    public String toString() {
        String firstLine = String.format("%s %s %s\r\n", this.httpVersion, this.httpCode.getCode(), this.httpCode.getMessage());
        String paramsToString = "";

        for (HeaderParam parameter : params) {
            paramsToString = String.format("%s\r\n%s", paramsToString, parameter.toString());
        }
        paramsToString = String.format("%s\r\n\r\n",paramsToString);
        
        String response = String.format("%s %s %s", firstLine, paramsToString, body);

        return response;
    }
}

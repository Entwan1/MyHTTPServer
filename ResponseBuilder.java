import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

import Enums.HttpCode;

import java.util.Optional;

import Models.Response;
import Models.HeaderParam;

public class ResponseBuilder {

    private final FileManager fileManager;

    private final Logger logger;

    private Response response;

    ResponseBuilder(){
        this.fileManager = new FileManager();
        this.logger = Logger.getLogger("app_logger");
        this.response = new Response();
    }

    public ResponseBuilder buildResponseBody(String requestedPath) {
        
        Optional<String> fileContent = fileManager.getFileToString(requestedPath);

        if (fileContent.isPresent()){
            String length = String.valueOf(fileContent.get().getBytes(StandardCharsets.UTF_8).length);

            this.response.setHttpCode(HttpCode.c200);
            this.response.setBody(fileContent.get());
            this.response.addParameter(new HeaderParam("Content-Length", length));
        }
        else {
            this.response.setHttpCode(HttpCode.c404);
        }

        return this;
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
package src;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import java.util.Optional;

import src.Enums.HttpCode;
import src.Models.HeaderParam;
import src.Models.Response;
import src.Service.FileService;

public class ResponseBuilder {

    private final FileService fileManager;

    private final Logger logger;

    private Response response;

    ResponseBuilder(){
        this.fileManager = new FileService();
        this.logger = Logger.getLogger("app_logger");
        this.response = new Response();
    }

    public ResponseBuilder buildResponseBody(String requestedPath) {
        
        requestedPath = String.format("files%s", requestedPath);
        Optional<String> fileContent = fileManager.getFileToString(requestedPath);

        if (fileContent.isPresent()){
            String length = String.valueOf(fileContent.get().getBytes(StandardCharsets.UTF_8).length);

            this.response.setHttpCode(HttpCode.c200);
            this.response.setBody(fileContent.get());
            this.response.addParameter(new HeaderParam("Content-Length", length));
        }
        else {
            Optional<String> file404Content = fileManager.getFileToString("files/error_files/404.html");
            if (file404Content.isPresent()){
                String length = String.valueOf(file404Content.get().getBytes(StandardCharsets.UTF_8).length);

                this.response.setHttpCode(HttpCode.c404);
                this.response.setBody(file404Content.get());
                this.response.addParameter(new HeaderParam("Content-Length", length));
            }
            else{
                this.response.setHttpCode(HttpCode.c500);
            }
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
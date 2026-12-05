package entwan.myhttpserver;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import entwan.myhttpserver.Constants.FileConstants;
import entwan.myhttpserver.Constants.HttpConstants;
import entwan.myhttpserver.Constants.ServerConstants;
import entwan.myhttpserver.Enums.HttpCode;
import entwan.myhttpserver.Enums.HttpMethod;
import entwan.myhttpserver.Exceptions.RequestMethodException;
import entwan.myhttpserver.Exceptions.RequestParamException;
import entwan.myhttpserver.Exceptions.RequestParsingException;
import entwan.myhttpserver.Models.Request;
import entwan.myhttpserver.Models.Response;
import entwan.myhttpserver.Service.FileService;
import entwan.myhttpserver.Service.StreamService;

public class Connection {

    private Socket socket;

    private InputStream inStream;

    private OutputStream outStream;

    private StreamService streamService;

    private FileService fileService;

    private Configuration conf;

    private static final Logger log =  LoggerFactory.getLogger(Connection.class);

    public Connection(Configuration conf, Socket socket) {
        this.socket = socket;
        this.streamService = new StreamService();
        this.fileService = new FileService();
        this.conf = conf;
        try {
            log.info("Connection received from : {}", getInfos());
            this.inStream = socket.getInputStream();
            this.outStream = socket.getOutputStream();
            handle();
        }
        catch (IOException exception) {
            log.warn(exception.getMessage());
        }
    }
    
    public void handle() throws IOException {

        RequestBuilder requestBuilder = new RequestBuilder();
        ResponseBuilder responseBuilder = new ResponseBuilder();

        Boolean connectionAlive = true;
        while (connectionAlive) {
            Optional<Request> request = getRequestIfExist(requestBuilder);

            /*
            if (request.isPresent() && request.get().getIsKeepAlive()){
                connectionAlive = true;
            }*/
            String response = buildResponse(responseBuilder, request).toString();
            try {
                streamService.writeStringStream(outStream, response);
                String logMsg = String.format("%s %s %s", ServerConstants.LOG_DELIMITER, response, ServerConstants.LOG_DELIMITER);
                log.info("Response sent to the client : {}", logMsg);
            }
            catch (IOException exception){
                connectionAlive = false;
                log.warn(exception.getMessage(), exception);
            }   
        }
    }

    public String getInfos(){
        return this.socket.getInetAddress().getHostName();
    }

    private Optional<Request> getRequestIfExist(RequestBuilder requestBuilder) throws IOException {
        try {
            return buildRequestFromStream(requestBuilder);
        }
        catch (RequestParsingException exception) {
            log.warn("The request could not be parsed : {}", exception.getMessage());
            return Optional.empty();
        }
        catch (RequestMethodException exception) {
            log.warn("HTTP method error : {}", exception.getMessage());
            return Optional.empty();
        }
    }

    private Optional<Request> buildRequestFromStream(RequestBuilder requestBuilder) throws IOException, RequestParsingException, RequestMethodException {
        String firstLine = streamService.readLine(this.inStream);
        if (firstLine == null) {
            log.debug("the first line is empty, no request");
            return Optional.empty();
        }
        String[] firstLineSplited = firstLine.split(" ");
        if (firstLineSplited.length != 3) {
            throw new RequestParsingException("The first line of the request is malformed");
        }
        requestBuilder.parseRequestType(firstLineSplited[0])
            .parseFilePath(firstLineSplited[1])
            .parseHTTPVersion(firstLineSplited[2]);
        
        String current = streamService.readLine(inStream);
        while (current != null) {
            String[] splited = current.split(":");

            if (splited.length == 2){
                try {
                    requestBuilder.parseHTTPParameter(splited[0], splited[1]);
                }
                catch (RequestParamException exception){
                    log.warn(exception.getMessage());
                }
            }
            current = streamService.readLine(inStream);
        }
        Request request = requestBuilder.getRequest();

        if (request.getHttpMethod().equals(HttpMethod.POST)){
            throw new RequestMethodException("The POST method is not supported for now");
        }
        
        return Optional.of(request);
    }

    private Response buildResponse(ResponseBuilder responseBuilder, Optional<Request> requestIfExists) {

        if (requestIfExists.isEmpty()){
            return buildErrorResponse(HttpCode.c400, responseBuilder);
        }
        Request request = requestIfExists.get();
        Optional<String> fileContent = fileService.getFileToString(formatPath(request.getRequestedPath()));
        
        if (fileContent.isEmpty()){
            return buildErrorResponse(HttpCode.c404, responseBuilder);
        }
        return responseBuilder.setHttpVersion(request.getHttpVersion())
            .setHttpCode(HttpCode.c200)
            .setResponseBody(fileContent.get())
            .getResponse();
    }

    private Response buildErrorResponse(HttpCode code, ResponseBuilder builder) {

        String error_path = String.format("%s\\%s", this.conf.getErrorDir(), code.getCode().concat(FileConstants.HTML_EXTENSION));
        Optional<String> error_Content = fileService.getFileToString(error_path);

        if (error_Content.isEmpty()){
            return buildError500Response(builder);
        }
        return builder.setHttpVersion(HttpConstants.VERSION)
            .setHttpCode(code)
            .setResponseBody(error_Content.get())
            .getResponse();
    }

    private Response buildError500Response(ResponseBuilder builder) {
        return builder.setHttpVersion(HttpConstants.VERSION)
            .setHttpCode(HttpCode.c500)
            .setResponseBody("<h1> Error 500: Unexpected server error </h1>")
            .getResponse();
    }

    private String formatPath(String path){
        log.debug("Requested path : {}", path);
        if (path.equals(FileConstants.SERVER_ROOT)){
            return this.conf.getRoot().concat(FileConstants.DEFAULT_FILE);
        }
        if (path.equals(String.format("/%s", FileConstants.ERROR_CSS))){
            return this.conf.getErrorDir().concat(path);
        }
        return this.conf.getRoot().concat(path);
    }
}

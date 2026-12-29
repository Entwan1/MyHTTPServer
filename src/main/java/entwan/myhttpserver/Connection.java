package entwan.myhttpserver;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import entwan.myhttpserver.Constants.ServerConstants;
import entwan.myhttpserver.Enums.HttpMethod;
import entwan.myhttpserver.Exceptions.RequestMethodException;
import entwan.myhttpserver.Exceptions.RequestParamException;
import entwan.myhttpserver.Exceptions.RequestParsingException;
import entwan.myhttpserver.Models.Request;
import entwan.myhttpserver.Models.Response;
import entwan.myhttpserver.Service.StreamService;
import entwan.myhttpserver.Service.FileService;

public class Connection {

    private Socket socket;

    private InputStream inStream;

    private OutputStream outStream;

    private StreamService streamService;

    private FileService fileService;

    private Configuration conf;

    private ResponseAlgorithm algo;

    private static final Logger log =  LoggerFactory.getLogger(Connection.class);

    public Connection(Configuration conf, Router router, FileService fileService, Socket socket) {
        this.socket = socket;
        this.streamService = new StreamService();
        this.fileService = fileService;
        this.algo = new ResponseAlgorithm(conf, fileService, router);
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
        ResponseBuilder responseBuilder = new ResponseBuilder(this.streamService);

        while (true) {
            Optional<Request> request = getRequestIfExist(requestBuilder);

            Response response = this.algo.buildResponse(responseBuilder, request);
            String header = response.getHeader();
            try {
                streamService.sendResponse(outStream, header, response.getBody());
                String logMsg = String.format("%s %s %s", ServerConstants.LOG_DELIMITER, header, ServerConstants.LOG_DELIMITER);
                log.info("Response header sent to the client : {}", logMsg);
            }
            catch (IOException exception){
                log.warn(exception.getMessage(), exception);
                this.inStream.close();
                this.outStream.close();
                this.socket.close();
                break;
            }
            if (request.isEmpty() || !response.isKeepAlive()) {
                log.info("The connexion has been ended by the server.");
                this.inStream.close();
                this.outStream.close();
                this.socket.close();
                break;
            }
        }
    }

    public String getInfos(){
        return this.socket.getRemoteSocketAddress().toString();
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

        if (!request.getHttpMethod().equals(HttpMethod.GET)){
            throw new RequestMethodException("Only get request are supported");
        }
        
        return Optional.of(request);
    }
}

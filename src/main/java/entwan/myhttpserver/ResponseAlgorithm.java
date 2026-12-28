package entwan.myhttpserver;

import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import entwan.myhttpserver.Constants.FileConstants;
import entwan.myhttpserver.Constants.HeaderConstants;
import entwan.myhttpserver.Constants.HttpConstants;
import entwan.myhttpserver.Enums.FileType;
import entwan.myhttpserver.Enums.HttpCode;
import entwan.myhttpserver.Exceptions.RequestContentTypeException;
import entwan.myhttpserver.Exceptions.ResourceNotAccessibleException;
import entwan.myhttpserver.Models.Request;
import entwan.myhttpserver.Models.Resource;
import entwan.myhttpserver.Models.Response;
import entwan.myhttpserver.Service.FileService;
import entwan.myhttpserver.Models.Route.*;


public class ResponseAlgorithm {

    private FileService fileService;

    private Configuration conf;

    private Router router;

    private static final Logger log =  LoggerFactory.getLogger(ResponseAlgorithm.class);

    ResponseAlgorithm(Configuration conf, FileService fileService, Router router){
        this.conf = conf;
        this.fileService = fileService;
        this.router = router;
    }

    public Response buildResponse(ResponseBuilder responseBuilder, Optional<Request> requestIfExists) {
        responseBuilder.reset();
        
        if (requestIfExists.isEmpty()){
            return buildErrorResponse(HttpCode.c400, responseBuilder);
        }
        Request request = requestIfExists.get();
        try {
            Resource resource = getFileResource(request.getRequestedPath(), request.getFileType());
            Optional<String> fileContent = fileService.getFileToString(resource.path());

            if (fileContent.isEmpty()){
                String msg = "The file does not exists but the route is accessible";
                log.error(msg);
                throw new Error(msg);
            }
            String connection = request.isKeepAlive() ? HeaderConstants.Values.KEEP_ALIVE : HeaderConstants.Values.CLOSED;
            return responseBuilder.setHttpVersion(request.getHttpVersion())
                .setHttpCode(HttpCode.c200)
                .setParameter(HeaderConstants.Parameter.CONNECTION, connection)
                .setParameter(HeaderConstants.Parameter.CONTENT_TYPE, resource.type().getType())
                .setResponseBody(fileContent.get())
                .getResponse();
        }
        catch (ResourceNotAccessibleException exception){
            log.warn(exception.getMessage());
            return buildErrorResponse(HttpCode.c404, responseBuilder);
        }
        catch (RequestContentTypeException exception){
            log.warn(exception.getMessage());
            return buildErrorResponse(HttpCode.c400, responseBuilder);
        }
    }

    private Response buildErrorResponse(HttpCode code, ResponseBuilder builder) {

        String error_path = String.format("%s\\%s", this.conf.getErrorDir(), code.getCode().concat(FileConstants.HTML_EXTENSION));
        Optional<String> contentIfExists = fileService.getFileToString(error_path);

        String content = contentIfExists.orElse("<h1> Error 500: Unexpected server error </h1>");
        
        return builder.setHttpVersion(HttpConstants.VERSION)
            .setHttpCode(code)
            .setParameter(HeaderConstants.Parameter.CONNECTION, HeaderConstants.Values.CLOSED)
            .setParameter(HeaderConstants.Parameter.CONTENT_TYPE, FileType.HTML.getType())
            .setResponseBody(content)
            .getResponse();
    }

    private Resource getFileResource(String path, FileType contentType) throws ResourceNotAccessibleException, RequestContentTypeException {
        log.info("Path of the request : {}", path);

        Optional<Route> route = router.getRouteIfAccessible(path);
        if (route.isEmpty()){
            throw new ResourceNotAccessibleException("The requested path is not accessible");
        }
        FileRoute fileRoute = (FileRoute) route.get();
        FileType extFileType = FileType.getFromExtension(fileRoute.getFilePath().split("\\.", -1)[1]);

        if (contentType == null) {
            log.warn("No content-type, using extension type");
            return new Resource(fileRoute.getFilePath(), extFileType);
        }
        if (!extFileType.equals(contentType)){
            throw new RequestContentTypeException("The Content-Type and path extension are incompatible");
        }
        return new Resource(fileRoute.getFilePath(), contentType);
    }
}

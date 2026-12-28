package entwan.myhttpserver.Service;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StreamService {

    private static final Logger log =  LoggerFactory.getLogger(StreamService.class);
    
    public StreamService() {
    }

    public Integer bytesAvailable(InputStream inputStream) throws IOException{
        return inputStream.available();
    }

    public String readLine(InputStream inputStream) throws IOException {
        int currentByte;
        int previousByte = -1;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int bytesNumber = 0;

        while (true){
            currentByte = inputStream.read();
            buffer.write(currentByte);
            bytesNumber ++;

            if (currentByte == -1){
                throw new IOException("The client has ended the connection");
            }
            if (currentByte == '\n' && previousByte == '\r' && bytesNumber <= 2){
                log.debug("No bytes left in the stream");
                return null;
            }
            if (currentByte == '\n' && previousByte == '\r'){
                break;
            }
            previousByte = currentByte;
        }
        return buffer.toString().substring(0, bytesNumber-2);
    }

    public byte[] stringToBytes(String string) {
        return string.getBytes(Charset.forName("UTF-8"));
    }

    public void sendResponse(OutputStream outputStream, String header, byte[] body) throws IOException {
        outputStream.write(header.getBytes(Charset.forName("UTF-8")));
        outputStream.write(body);
        outputStream.flush();
    }
}

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class RequestParser{

    private final InputStream inStream;    

    public RequestParser(InputStream in){
        this.inStream = in;
    }

    public String readLine(InputStream inputStream) throws IOException {
    
        int currentByte;
        int previousByte = -1;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int bytesNumber = 0;

        while(true){
            currentByte = inputStream.read();
            buffer.write(currentByte);
            bytesNumber ++;

            if (currentByte == -1){
                return null;
            }
            if (currentByte == '\n' && previousByte == '\r' && bytesNumber<= 2){
                return null;
            }
            if (currentByte == '\n' && previousByte == '\r'){
                break;
            }
            previousByte = currentByte;
        }
        return buffer.toString().substring(0, bytesNumber-2);
    }

    public List<String> readHeader(InputStream Stream) throws IOException{
        List<String> header = new ArrayList<String>();
        String lect;
        while(true){
            lect = readLine(Stream);
            if(lect == null){
                break;
            }
            header.add(lect);
        }
        return header;
    }

    public void parse() throws IOException{
        List<String> input = readHeader(inStream);
        for(String line : input){
            String[] splitedLine = line.split("\\s+");
            for(String w : splitedLine){
                System.out.println(w);
            }
        }
    }
}
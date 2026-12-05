package entwan.myhttpserver;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Configuration {

    private static final Logger log =  LoggerFactory.getLogger(Configuration.class);

    private int port;

    private int maxConnections;

    private String root;

    private String errorDir;

    public Configuration() {
        
        Properties properties = new Properties();

        try {
            InputStream input = new FileInputStream(System.getProperty("config.file"));
            properties.load(input);
        }
        catch (Exception exception) {
            log.error("Unable to load the configuration file of the server", exception);
            throw new Error();
        }

        this.root = properties.getProperty("server.dir.root");
        this.errorDir = properties.getProperty("server.dir.error");
        this.port = Integer.parseInt(properties.getProperty("server.port"));
        this.maxConnections = Integer.parseInt(properties.getProperty("server.max-connections"));
    }

    public int getPort() {
        return port;
    }

    public String getRoot() {
        return root;
    }

    public int getMaxConnections() {
        return maxConnections;
    }
    public String getErrorDir() {
        return errorDir;
    }
}

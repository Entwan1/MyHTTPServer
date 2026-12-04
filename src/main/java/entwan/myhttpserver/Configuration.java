package entwan.myhttpserver;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Configuration {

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
            String msg = String.format("Unable to load the configuration : %s", exception.getMessage());
            System.err.println(msg);
            throw new Error(msg);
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

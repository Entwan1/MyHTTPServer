package entwan.myhttpserver.Constants;

public final class HttpConstants {

    public static final String VERSION = "http/1.1";

    public static final class Header {
        public static final String ACCEPT = "Accept";
        public static final String HOST = "Host";
        public static final String CONNECTION = "Connection";
        public static final String CONTENT_LENGHT = "Content-Length";
    }

    public static final class Values {
        public static final String KEEP_ALIVE = "keep-alive";
        public static final String CLOSE = "close";
    }

    public static final class Methods {
        public static final String GET = "GET";
        public static final String POST = "POST";
    }
}

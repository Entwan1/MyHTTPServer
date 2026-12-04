package entwan.myhttpserver.Enums;

public enum FileType {
    CSS("css", "text/css"),
    HTML("html", "text/html"),
    JS("js", "text/js");

    private final String extension;
    private final String type;

    FileType(String extension, String type) {
        this.extension = extension;
        this.type = type;
    }

    public String getExtension() {
        return extension;
    }

    public String getType(){
        return type;
    }
}
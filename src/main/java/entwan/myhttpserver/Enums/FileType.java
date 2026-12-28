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

    public static FileType getFromExtension(String extension) {
        for (FileType fileType : values()) {
            if (fileType.getExtension().equalsIgnoreCase(extension)) {
                return fileType;
            }
        }
        throw new IllegalArgumentException(String.format("Extension non supportée : %s", extension));
    }
    
    public static FileType getFromType(String type) {
        for (FileType fileType : values()) {
            if (fileType.getType().equalsIgnoreCase(type.strip())) {
                return fileType;
            }
        }
        throw new IllegalArgumentException(String.format("FileType non supportée : %s", type.strip()));
    }
}
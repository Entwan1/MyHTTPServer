package entwan.myhttpserver.Models;

import entwan.myhttpserver.Enums.FileType;

public record Resource(String path, FileType type) {
}

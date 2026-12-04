package entwan.myhttpserver.Models;

public class HeaderParam {
    private String parameter;
    private String value;

    public HeaderParam(String parameter, String value){
        this.parameter = parameter;
        this.value = value;
    }

    @Override
    public String toString(){
        return String.format("%s: %s", this.parameter, this.value);
    }
}
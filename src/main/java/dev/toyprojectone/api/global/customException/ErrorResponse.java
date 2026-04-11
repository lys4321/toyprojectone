package dev.toyprojectone.api.global.customException;

public class ErrorResponse {
    private final int code;
    private final String message;
    private final String source;

    public ErrorResponse(int code, String message, String source){
        this.code = code;
        this.message = message;
        this.source = source;
    }

    public int getCode(){
        return code;
    }

    public String getMessage(){
        return message;
    }

     public String getSource(){
        return source;
     }
}

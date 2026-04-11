package dev.toyprojectone.api.global.customException;

public class CustomException extends RuntimeException{
    private final CodeEnum codeEnum;

    public CustomException(CodeEnum codeEnum){
        super(codeEnum.getMessage());
        this.codeEnum = codeEnum;
    }

    public CodeEnum getCodeEnum(){
        return codeEnum;
    }
}

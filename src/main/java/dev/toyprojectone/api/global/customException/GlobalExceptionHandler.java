package dev.toyprojectone.api.global.customException;

import org.hibernate.validator.internal.constraintvalidators.bv.number.sign.NegativeValidatorForShort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final NegativeValidatorForShort negativeValidatorForShort;

    public GlobalExceptionHandler(NegativeValidatorForShort negativeValidatorForShort) {
        this.negativeValidatorForShort = negativeValidatorForShort;
    }

    // 커스텀 최상위 Exception
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handelCustomException(CustomException e){
        CodeEnum code = e.getCodeEnum();

        ErrorResponse response = new ErrorResponse(
                code.getCode(),
                code.getMessage(),
                code.getSource()
        );

        return ResponseEntity
                .status(code.getCode())
                .body(response);
    }


    // 오리지날 최상위 Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e){
        CodeEnum code = CodeEnum.SERVER_INTERNAL_ERROR;

        ErrorResponse response = new ErrorResponse(
                code.getCode(),
                code.getMessage(),
                code.getSource()
        );

        return ResponseEntity
                .status(code.getCode())
                .body(response);
    }
}

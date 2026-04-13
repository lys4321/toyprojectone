package dev.toyprojectone.api.global.customException;

import com.mongodb.MongoException;
import org.hibernate.validator.internal.constraintvalidators.bv.number.sign.NegativeValidatorForShort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    //??
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private ResponseEntity<ErrorResponse> buildResponseEntity(CodeEnum code){
        ErrorResponse response = new ErrorResponse(
                code.getCode(),
                code.getMessage(),
                code.getSource()
        );

        return ResponseEntity
                .status(code.getCode())
                .body(response);
    }


    @ExceptionHandler(MongoException.class)
    public ResponseEntity<ErrorResponse> handleMongoException(MongoException e){
        log.error("MongoDB Error: ", e);

        return buildResponseEntity(CodeEnum.MONGO_FAIL);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponse> handleDbException(DataAccessException e){
        CodeEnum code = CodeEnum.DB_QUERY_FAIL;
        Throwable cause = e.getRootCause();

        log.error("Database Error (JPA/Postgres): ", e);

        if(cause instanceof SQLException){
            String sqlState = ((SQLException) cause).getSQLState();

            if("08001".equals(sqlState)) code = CodeEnum.DB_CONNECTION_FAIL;
        }

        return buildResponseEntity(code);
    }

    // 커스텀 최상위 Exception
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handelCustomException(CustomException e){
        CodeEnum code = e.getCodeEnum();

        log.error("Custom Error [{}]: {}", code.name(), code.getMessage(), e);

        return buildResponseEntity(code);
    }

    // 오리지날 최상위 Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e){
        log.error("Exception Error: ", e);

        return buildResponseEntity(CodeEnum.SERVER_INTERNAL_ERROR);
    }
}

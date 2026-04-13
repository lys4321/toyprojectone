package dev.toyprojectone.api.global.dto;

import dev.toyprojectone.api.domain.item.dto.ResponseItemDTO;

public class ResponseDTO<T> {
    private final boolean success;
    private final int code;
    private final String message;
    private final T data;

    private ResponseDTO(boolean success, int code, String message, T data){
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ResponseDTO<T> success(String message, T data){
        return new ResponseDTO<>(true, 200, message, data);
    }

    public static <T> ResponseDTO<T> fail(String message){
        return new ResponseDTO<>(false, 500, message, null);
    }

    public boolean isSuccess() { return success; }
    public int getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
}

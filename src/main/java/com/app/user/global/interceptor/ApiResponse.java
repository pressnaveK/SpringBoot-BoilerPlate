package com.app.user.global.interceptor;

public class ApiResponse <T> {
    private boolean success;
    private T data;
    private String message;

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.data = data;
        this.message = message;
    }
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Success", data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }
    //Getters
    public boolean getSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }
}

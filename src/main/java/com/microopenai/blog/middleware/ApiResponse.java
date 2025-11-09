package com.microopenai.blog.middleware;

public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;

    // 构造函数、Getter 和 Setter 略
    public ApiResponse() {

    }
    public ApiResponse(T data) {
        this.data = data;
    }
    public ApiResponse(String message) {
        this.message = message;
    }
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}

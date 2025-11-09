package com.microopenai.blog.middleware;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseResult<T> {
    /**
     * 状态码
     */
    private Integer code = 200;
    /**
     * 提示信息，如果有错误时，前端可以获取该字段进行提示
     */
    private String msg = "操作成功";
    /**
     * 查询到的结果数据，
     */
    private T data;

    public ResponseResult() {}
    public ResponseResult(Integer code) {
        this.code = code;
    }
    public ResponseResult(String msg) {
        this.msg = msg;
    }
    public ResponseResult(T data) {
        this.data = data;
    }
    public ResponseResult(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public ResponseResult(Integer code, T data) {
        this.code = code;
        this.data = data;
    }

    public ResponseResult(String msg, T data) {
        this.msg = msg;
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ResponseResult(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
}
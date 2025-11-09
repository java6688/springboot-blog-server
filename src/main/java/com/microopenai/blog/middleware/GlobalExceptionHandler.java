package com.microopenai.blog.middleware;

import com.alibaba.fastjson.JSON;
import com.microopenai.blog.utils.WebUtils;
import net.sf.jsqlparser.util.validation.metadata.DatabaseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ResponseResult<Object>> handleDBException(DatabaseException e) {
        ResponseResult<Object> response = new ResponseResult<>();
        response.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setMsg(e.getMessage());
        // 可根据需要设置其他字段

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
//    @ExceptionHandler(AccessDeniedException.class)
//    public ResponseResult handleAccessDeniedException(AccessDeniedException ex) {
//
//        ResponseResult result = new ResponseResult(HttpStatus.FORBIDDEN.value(),"您的权限不足");
//        String json = JSON.toJSONString(result);
//        //处理异常
//        WebUtils.renderString(response,json);
//
//        // 构建自定义的错误信息对象
//        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.FORBIDDEN, "Access Denied", ex.getMessage());
//
//        // 返回错误信息和对应的HTTP状态码
//        return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
//    }
}

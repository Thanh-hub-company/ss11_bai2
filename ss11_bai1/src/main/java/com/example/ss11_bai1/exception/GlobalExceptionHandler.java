package com.example.ss11_bai1.exception;

import com.example.ss11_bai1.dto.ApiResponseError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleAllExceptions(Exception e) {
        // Ghi lại đầy đủ chi tiết vị trí và danh sách lỗi (Stack Trace) vào file Log/Console
        log.error("Lỗi hệ thống xảy ra: ", e);

        // Chuẩn bị response trả về cho phía Client (Ẩn chi tiết lỗi nội bộ để bảo mật)
        ApiResponseError errorResponse = new ApiResponseError(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "Đã có lỗi hệ thống xảy ra, vui lòng liên hệ quản trị viên!"
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

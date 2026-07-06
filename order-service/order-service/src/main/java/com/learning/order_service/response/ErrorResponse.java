package com.learning.order_service.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponse {
    //Global Error Response Class
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

}

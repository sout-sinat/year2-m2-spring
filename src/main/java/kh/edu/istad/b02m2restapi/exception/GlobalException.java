package kh.edu.istad.b02m2restapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?>  handleResponseStatusException(ResponseStatusException e){

//        Map<String, Object>body= new HashMap<>();
//        body.put("message", e.getReason());
//        body.put("status", e.getStatusCode());
//        body.put("timestamp",System.currentTimeMillis());

        RestErrorResponse<?> restErrorResponse=RestErrorResponse.builder()
                .message("Business Logic Error, Pls check")
                .status(e.getStatusCode().value())
//                .timestamp(LocalDateTime.now())
                .timestamp(LocalTime.from(LocalDateTime.now()))
                .detail(e.getReason())
                .build();

        return ResponseEntity.status(e.getStatusCode())
                .body(restErrorResponse);

    }

}

package co.istad.springmvcy2.exception;

import lombok.extern.slf4j.Slf4j;
<<<<<<< HEAD
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
=======
import org.springframework.http.ResponseEntity;
>>>>>>> 7dabc1135da61c55b61dc2a3eeb4e73c25d84817
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
<<<<<<< HEAD
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
=======
import java.util.HashMap;
>>>>>>> 7dabc1135da61c55b61dc2a3eeb4e73c25d84817
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

<<<<<<< HEAD
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException e){

        List<Map<String, Object>> error = new ArrayList<>();

        e.getFieldErrors().forEach(fieldError -> {
            Map<String, Object> map = new HashMap<>();
            map.put("Files: ", fieldError.getField());
            map.put("Reason", fieldError.getDefaultMessage());
            error.add(map);
        });

        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Request content is invalid"
        );
        pd.setProperty("errors: ", error);

        return pd;
    }

=======
>>>>>>> 7dabc1135da61c55b61dc2a3eeb4e73c25d84817
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){
        log.error("Response status exception occurred");
        log.error("Status: {}", e.getStatusCode());
        log.error("Reason: {}", e.getReason());

        RestErrorResponse<?> response = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .status(e.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .details(e.getReason())
                .build();

        return ResponseEntity.status(e.getStatusCode()).body(response);
    }

}

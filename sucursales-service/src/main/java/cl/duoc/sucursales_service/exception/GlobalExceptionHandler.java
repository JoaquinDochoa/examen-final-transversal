package cl.duoc.sucursales_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> errorGenerico(RuntimeException ex){
        String mensaje = ex.getMessage();

        return new ResponseEntity<>(
                new ErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        "Error genérico",
                        mensaje,
                        LocalDateTime.now()
                ), HttpStatus.BAD_REQUEST);
    }
}
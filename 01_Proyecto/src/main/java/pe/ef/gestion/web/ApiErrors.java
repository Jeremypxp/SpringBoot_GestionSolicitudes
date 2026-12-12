package pe.ef.gestion.web;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.dao.*;import java.time.*;import java.util.*;import jakarta.validation.*;
import org.springframework.web.bind.*;
import org.springframework.http.converter.HttpMessageNotReadableException;import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
@RestControllerAdvice public class ApiErrors {
 @ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> missing(Exception e){return response(404,"NOT_FOUND",e.getMessage());}
 @ExceptionHandler({IllegalArgumentException.class,MethodArgumentNotValidException.class,ConstraintViolationException.class,HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class,MissingServletRequestParameterException.class}) ResponseEntity<?> bad(Exception e){return response(400,"INVALID_INPUT",e.getMessage());}
 @ExceptionHandler({IllegalStateException.class,OptimisticLockingFailureException.class,DataIntegrityViolationException.class}) ResponseEntity<?> conflict(Exception e){return response(409,"CONFLICT",e.getMessage());}
 private ResponseEntity<?> response(int status,String code,String message){return ResponseEntity.status(status).body(Map.of("codigo",code,"mensaje",Objects.toString(message,"Error"),"fecha",LocalDateTime.now().toString()));}
}

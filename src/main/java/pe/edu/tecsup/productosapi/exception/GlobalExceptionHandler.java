package pe.edu.tecsup.productosapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    /**
     *  Manejador de excepción para RecursoNoEncontradoException
     * @param ex
     * @return
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ProblemDetail noEncontrado(RecursoNoEncontradoException ex) {
        log.warn("Recurso no encontrado", ex);

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, ex.getMessage());

        problema.setTitle("Recurso no encontrado");

        return problema;
    }

    /**
     *  Manejador de excepción para ClienteNoEncontradoException
     * @param ex
     * @return
     */
    @ExceptionHandler(ClienteNoEncontradoException.class)
    public ProblemDetail clienteNoEncontrado(ClienteNoEncontradoException ex) {
        log.warn("Cliente no encontrado", ex);

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, ex.getMessage());

        problema.setTitle("Cliente no encontrado");

        return problema;
    }

    /**
     *  Manejador de excepción para ReglaNegocioException
     * @param ex
     * @return
     */
    @ExceptionHandler(ReglaNegocioException.class)
    public ProblemDetail reglaNegocio(ReglaNegocioException ex) {
        log.warn("Regla de negocio incumplida: {}", ex.getMessage());

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT, ex.getMessage());

        problema.setTitle("Regla de negocio incumplida");

        return problema;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail inesperado(Exception ex) {
        log.error("Error no controlado", ex);
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocurrió un error inesperado. Intente nuevamente.");
        problema.setTitle("Error interno");
        return problema;
    }


    @Override
    protected @Nullable ResponseEntity<Object>
    handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                 HttpHeaders headers,
                                 HttpStatusCode status,
                                 WebRequest request) {

        Map<String, String> errores = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage()));

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Revise los campos indicados");

        problema.setTitle("Datos inválidos");
        problema.setProperty("errores", errores);

        return handleExceptionInternal(ex, problema, headers, status, request);

    }
}

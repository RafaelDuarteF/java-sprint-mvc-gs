package com.futureofwork.upskill.api.exception;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
        protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                      HttpHeaders headers,
                                      HttpStatusCode status,
                                      WebRequest request) {
        List<String> details = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.toList());
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),
            "Validação", "Dados inválidos fornecidos.", details);
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handleUsuarioNaoEncontrado(UsuarioNaoEncontradoException ex) {
        return buildError(HttpStatus.NOT_FOUND, "Usuário não encontrado", ex.getMessage());
    }

    @ExceptionHandler(TrilhaNaoEncontradaException.class)
    public ResponseEntity<ErrorResponse> handleTrilhaNaoEncontrada(TrilhaNaoEncontradaException ex) {
        return buildError(HttpStatus.NOT_FOUND, "Trilha não encontrada", ex.getMessage());
    }

    @ExceptionHandler(CompetenciaNaoEncontradaException.class)
    public ResponseEntity<ErrorResponse> handleCompetenciaNaoEncontrada(CompetenciaNaoEncontradaException ex) {
        return buildError(HttpStatus.NOT_FOUND, "Competência não encontrada", ex.getMessage());
    }

    @ExceptionHandler(MatriculaNaoEncontradaException.class)
    public ResponseEntity<ErrorResponse> handleMatriculaNaoEncontrada(MatriculaNaoEncontradaException ex) {
        return buildError(HttpStatus.NOT_FOUND, "Matrícula não encontrada", ex.getMessage());
    }

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<ErrorResponse> handleRecursoDuplicado(RecursoDuplicadoException ex) {
        return buildError(HttpStatus.UNPROCESSABLE_ENTITY, "Recurso duplicado", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeral(Exception ex) {
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno", ex.getMessage());
    }

    private ResponseEntity<ErrorResponse> buildError(HttpStatus status, String error, String message) {
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(), status.value(), error, message, List.of());
        return ResponseEntity.status(status).body(errorResponse);
    }
}

package br.com.educacao.cadastro.de.veiculos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> tratarRecursoNaoEncontrado(
            ResourceNotFoundException exception,
            HttpServletRequest request
    ) {
        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("status", 404);
        resposta.put("erro", "404 Not Found");
        resposta.put("mensagem", exception.getMessage());
        resposta.put("caminho", request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resposta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacao(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        Map<String, String> erros = new LinkedHashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(erro ->
                erros.put(erro.getField(), erro.getDefaultMessage())
        );

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("status", 400);
        resposta.put("erro", "400 Bad Request");
        resposta.put("mensagem", "Um ou mais campos enviados são inválidos.");
        resposta.put("campos", erros);
        resposta.put("caminho", request.getRequestURI());

        return ResponseEntity.badRequest().body(resposta);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> tratarCorpoInvalido(
            HttpMessageNotReadableException exception,
            HttpServletRequest request
    ) {
        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("status", 400);
        resposta.put("erro", "400 Bad Request");
        resposta.put("mensagem", "O JSON está malformado ou contém valores incompatíveis com os tipos esperados.");
        resposta.put("caminho", request.getRequestURI());

        return ResponseEntity.badRequest().body(resposta);
    }

}

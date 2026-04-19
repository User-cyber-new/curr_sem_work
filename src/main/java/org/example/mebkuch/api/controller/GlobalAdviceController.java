package org.example.mebkuch.api.controller;

import org.example.mebkuch.api.dto.ErrorMessageDto;
import org.example.mebkuch.domain.exception.UserException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalAdviceController {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorMessageDto> handleUserAlreadyExistsException(UserException e){
        ErrorMessageDto errorMessageDto = ErrorMessageDto.builder()
                .messageError(e.getMessage())
                .build();

    return ResponseEntity.badRequest().body(errorMessageDto);
    }
}

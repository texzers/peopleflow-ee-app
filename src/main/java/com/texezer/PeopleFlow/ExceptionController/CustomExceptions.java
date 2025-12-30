package com.texezer.PeopleFlow.ExceptionController;

import com.texezer.PeopleFlow.ExceptionClasses.UserAlreadyExist;
import com.texezer.PeopleFlow.ExceptionClasses.UserNotFoundException;
import com.texezer.PeopleFlow.Pojo.Error;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class CustomExceptions {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> userNotFoundException(UserNotFoundException e){
        Error er = new Error(404,e.getMessage(),System.currentTimeMillis());
        return ResponseEntity.ok(er);
    }

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<?> userAlreadyExist(UserAlreadyExist e){
        Error er = new Error(409,e.getMessage(),System.currentTimeMillis());
        return ResponseEntity.ok(er);
    }
}

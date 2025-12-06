package com.mailsender;

import java.io.FileNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Globally {

	@ExceptionHandler (FileNotFoundException.class)
	public ResponseEntity<Object>fil(FileNotFoundException ff){
		return new ResponseEntity<>(ff.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}

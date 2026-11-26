package tn.iteam.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND)
public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String resName , String fieldName , String fieldValue) {

        super(String.format("%s not found for %s and value %s",resName,fieldName,fieldValue));
    }
}
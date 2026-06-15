package com.eazybytes.jobportal.exception;

import java.util.HashMap;
import java.util.Map;

public class RegistrationValidationException extends RuntimeException{
    Map<String,String> errors=new HashMap<>();
    public RegistrationValidationException(Map<String, String> errors){
        super("Registration failed!!");
        this.errors=errors;
    }
    public Map<String,String> getErrors(){
        return errors;
    }
}

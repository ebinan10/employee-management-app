package com.employee.error;


public class ResourceNotFound extends RuntimeException{

    public ResourceNotFound(String message){
        super(message);
    }

}

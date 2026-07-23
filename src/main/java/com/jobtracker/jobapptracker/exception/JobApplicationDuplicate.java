package com.jobtracker.jobapptracker.exception;

public class JobApplicationDuplicate extends RuntimeException{
    public JobApplicationDuplicate (String message){
        super(message);
    }
    
}

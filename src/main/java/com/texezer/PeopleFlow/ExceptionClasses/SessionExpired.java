package com.texezer.PeopleFlow.ExceptionClasses;

public class SessionExpired extends RuntimeException{
    public SessionExpired(String msg){
        super(msg);
    }
}

package com.texezer.PeopleFlow.ExceptionClasses;

public class UserAlreadyExist extends  RuntimeException{
    public UserAlreadyExist(String msg){
        super(msg);
    }
}

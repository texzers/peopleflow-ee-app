package com.texezer.PeopleFlow.Pojo;

public class Error {
    private Integer errorCode;
    private String msg;
    private long localDateAndTime;

    public Error() {
    }

    public Error(Integer errorCode, String msg, long localDateAndTime) {
        this.errorCode = errorCode;
        this.msg = msg;
        this.localDateAndTime = localDateAndTime;
    }

    public Integer getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public long getLocalDateAndTime() {
        return localDateAndTime;
    }

    public void setLocalDateAndTime(long localDateAndTime) {
        this.localDateAndTime = localDateAndTime;
    }
}

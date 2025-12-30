package com.texezer.PeopleFlow.Pojo;
public class ResetPassword {
    private String emailAddress;
    private String newPassword;
    private String authCode;


    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }


    public ResetPassword() {
    }

    public ResetPassword(String emailAddress, String newPassword, String authCode) {
        this.emailAddress = emailAddress;
        this.newPassword = newPassword;
        this.authCode = authCode;
    }


}


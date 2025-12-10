package com.fresco.ecommerce.errorBean;

import org.springframework.http.HttpStatus;

public class ErrorResponse {

    String msg;
    HttpStatus httpStatus;
    Long timeMill;

    public ErrorResponse(String msg, HttpStatus httpStatus) {
        this.msg = msg;
        this.httpStatus = httpStatus;
        this.timeMill = System.currentTimeMillis();
    }

    public ErrorResponse(){

    }

    @Override
    public String toString() {
        return "ErrorResponse{" +
                "msg='" + msg + '\'' +
                ", httpStatus=" + httpStatus +
                ", timeMill=" + timeMill +
                '}';
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public Long getTimeMill() {
        return timeMill;
    }

    public void setTimeMill(Long timeMill) {
        this.timeMill = timeMill;
    }
}

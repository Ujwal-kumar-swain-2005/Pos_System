package com.ujwal.Ujwal.Pos.System.PayLoad;


import com.ujwal.Ujwal.Pos.System.Entity.Status;

public class ApiResponse {
    private String message;
    private Object object;
    private Status status;

    public ApiResponse(String message, Object object, Status status) {
        this.message = message;
        this.object = object;
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }
}

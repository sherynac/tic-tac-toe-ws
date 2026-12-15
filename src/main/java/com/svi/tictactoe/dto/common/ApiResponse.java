package com.svi.tictactoe.dto.common;

import java.util.List;

public class ApiResponse <T>{

    private List<T> data;
    private String msg;

    public ApiResponse(List<T> data, String msg) {
        this.data = data;
        this.msg = msg;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}

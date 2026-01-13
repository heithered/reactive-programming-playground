package com.heithered.sec11.client;

public class ServerError extends RuntimeException {

    public ServerError() {
        super("server error");
    }
}

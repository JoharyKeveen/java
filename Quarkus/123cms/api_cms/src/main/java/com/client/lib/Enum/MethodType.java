package com.client.lib.Enum;

import io.vertx.core.http.HttpMethod;

public enum MethodType {
    GET("GET",HttpMethod.GET),POST("POST",HttpMethod.POST),PUT("PUT",HttpMethod.PUT),DELETE("DELETE",HttpMethod.DELETE);

    private final String name;
    private final HttpMethod type;

    MethodType(String name,HttpMethod type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public HttpMethod getType(){
        return type;
    }
}

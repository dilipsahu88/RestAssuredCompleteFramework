package com.rest.pojo.collection;

import java.util.List;

public class Request {

    private String url;
    private String method;
    List<ItemHeader> itemHeader;
    Body body;
    private String description;

    public Request(){}
    public Request(String url, String method, List<ItemHeader> itemHeader, Body body, String description){
        this.url = url;
        this.method = method;
        this.itemHeader = itemHeader;
        this.body = body;
        this.description = description;

    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public List<ItemHeader> getHeader() {
        return itemHeader;
    }

    public void setHeader(List<ItemHeader> itemHeader) {
        this.itemHeader = itemHeader;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }



}

package com.rest.pojo.collection;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionItem {
    private String name;
    private RequestDetails request;

    // Default constructor (required by Jackson/Gson)
    public CollectionItem() {}

    public CollectionItem(String name, RequestDetails request) {
        this.name  = name;
        this.request = request;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RequestDetails getRequest() {
        return request;
    }

    public void setRequest(RequestDetails request) {
        this.request = request;
    }
}

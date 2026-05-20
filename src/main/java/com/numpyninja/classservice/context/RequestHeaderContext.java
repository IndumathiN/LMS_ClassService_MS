package com.numpyninja.classservice.context;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

@Component
public class RequestHeaderContext {

    private static final ThreadLocal<HttpHeaders> headersHolder = new ThreadLocal<>();

    public void set(HttpHeaders headers) {
        headersHolder.set(headers);
    }

    public HttpHeaders get() {
        return headersHolder.get();
    }

    public void clear() {
        headersHolder.remove();
    }
}
package com.customServlet;

import java.util.HashMap;
import java.util.Map;

class ServletContainer {

    private Map<String, MyHttpServlet> servletMap = new HashMap<>();

    public ServletContainer() {
        servletMap.put("/hello", new HelloServlet());
    }

    public MyHttpServlet getServlet(String path) {
        return servletMap.get(path);
    }
}

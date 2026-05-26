package com.customServlet;

public class MyHttpServlet {

    public void service(Request req, Response res) throws Exception {
        
        if("GET".equals(req.method)) {
            doGet(req, res);
        } else if ("POST".equals(req.method)) {
            doPost(req, res);
        }
    }

    protected void doPost(Request req, Response res) throws Exception {
        res.write("POST not supported");
    }

    protected void doGet(Request req, Response res) throws Exception {
        res.write("GET not supported");
    }

}


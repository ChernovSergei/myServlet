package com.customServlet;

public class HelloServlet extends MyHttpServlet {

    @Override
    protected void doGet(Request req, Response res) throws Exception {
        res.write("Hello from MyServlet!");
    }
}

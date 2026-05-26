package com.customServlet;

import java.io.OutputStream;

class Response {
    private OutputStream output;

    public Response(OutputStream output) {
        this.output = output;
    }

    public void write(String body) throws Exception {
        String response = 
            "HTTP/1.1 200 OK\r\n" +
            "Content-Type: text/plain\r\n" +
            "\r\n" +
            body;

        output.write(response.getBytes());
    }

}

package com.customServlet;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MiniTomcat {

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8080);
        ServletContainer container = new ServletContainer();

        System.out.println("Server started on 8080");

        while (true) {
            Socket client = server.accept();

            InputStream input = client.getInputStream();
            OutputStream output = client.getOutputStream();

            BufferedReader reader = new BufferedReader(new InputStreamReader(input));

            //reading first row: GET /hello HTTP/1.1
            String line = reader.readLine();
            if (line == null) continue;

            System.out.println("Request: " + line);

            String[] parts = line.split(" ");
            String method = parts[0];
            String path = parts[1];

            //creating Request
            Request req = new Request();
            req.method = method;
            req.path = path;

            Response res = new Response(output);

            //looking for servlet
            MyHttpServlet servlet = container.getServlet(path);

            if (servlet != null) {
                servlet.service(req, res);
            } else {
                res.write("404 Not found");
            }

            client.close();
            //server.close();
        }
    }
}

package pl.umcs;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Collection;

public class WebServer {

    private final int port;
    private final Warehouse warehouse;

    public WebServer(int port, Warehouse warehouse) {

        this.port = port;
        this.warehouse = warehouse;
    }


    public void start() throws IOException {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server running on http://localhost:" + port);

        while (true) {
            Socket client = serverSocket.accept();
            handleClient(client);
        }
    }

    private void handleClient(Socket client) {
        try (client;
             OutputStream out = client.getOutputStream()
        ) {
            try {
                String body = buildHtmlPage();
                byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

                String response =
                        "HTTP/1.1 200 OK\r\n" +
                                "Content-Type: text/html; charset=utf-8\r\n" +
                                "Content-Length: " + bytes.length + "\r\n" +
                                "\r\n";

                out.write(response.getBytes(StandardCharsets.UTF_8));
                out.write(bytes);
                out.flush();

            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (IOException ignored) {
        }
    }

    private String buildHtmlPage() {
        StringBuilder html = new StringBuilder();

        html.append("<table border=\"1\">");
        html.append("<tr>");
        html.append("<th>ID</th>");
        html.append("<th>Nazwa</th>");
        html.append("<th>Cena</th>");
        html.append("<th>Ilość</th>");
        html.append("</tr>");

        for(Product product : warehouse.getProducts()){
            html.append("<tr>");

            html.append("<td>");
            html.append(product.id());
            html.append("</td>");

            html.append("<td>");
            html.append(product.name());
            html.append("</td>");

            html.append("<td>");
            html.append(warehouse.getPrice(product.id()));
            html.append("</td>");

            html.append("<td>");
            html.append(warehouse.getQuantities(product.id()));
            html.append("</td>");

            html.append("</tr>");
        }

        html.append("</table>");
    }
}
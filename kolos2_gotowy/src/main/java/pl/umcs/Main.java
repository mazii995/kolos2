package pl.umcs;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        DatabaseHandler databaseHandler = new DatabaseHandler();
        Warehouse warehouse = new Warehouse(databaseHandler);

        WebServer webServer = new WebServer(8000, warehouse);

        Server server = new Server(9000, warehouse);

        Thread serverThread = new Thread(() -> {
            try{
                server.start();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        Thread webThread = new Thread(() -> {
            try { webServer.start(); }
            catch (Exception e) { e.printStackTrace(); }
        });

        webThread.setDaemon(true);
        webThread.start();

        serverThread.setDaemon(true);
        serverThread.start();

        DiscountWindow window = new DiscountWindow(warehouse);
        window.setVisible(true);
    }


}

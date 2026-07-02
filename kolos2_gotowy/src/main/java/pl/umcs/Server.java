package pl.umcs;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final int port;
    private final Warehouse warehouse;

    public Server(int port, Warehouse warehouse){
        this.port = port;
        this.warehouse = warehouse;
    }

    public void start() throws IOException{
        ServerSocket serverSocket = new ServerSocket(port);

        while (true){
            Socket socket = serverSocket.accept();
            Cart cart = new Cart(socket, warehouse);
            Thread thread = new Thread(cart);
            thread.start();
        }
    }
}

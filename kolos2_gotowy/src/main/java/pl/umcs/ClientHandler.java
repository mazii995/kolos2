package pl.umcs;

import java.io.*;
import java.net.Socket;

public abstract class ClientHandler implements Runnable {
    protected final Socket socket;
    protected BufferedReader in;
    protected PrintWriter out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);

            String line;
            while ((line = in.readLine()) != null) {
                onLineReceived(line.trim());
            }
        } catch (IOException e) {
            System.err.println("connection lost");
        } finally {
            close();
        }
    }

    protected abstract void onLineReceived(String line);
    protected abstract void onDisconnect();

    private void close() {
        onDisconnect();
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (!socket.isClosed()) socket.close();
        } catch (IOException ignored) {}
    }
}

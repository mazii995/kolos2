package pl.umcs;

import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class Cart extends ClientHandler{

    private final Warehouse warehouse;
    private  final Map<Integer, Integer> quantities = new HashMap<>();
    private  final Map<Integer, Integer> prices = new HashMap<>();
    private boolean priceChangeConfirmed = false;

    public Cart(Socket socket, Warehouse warehouse){
        super(socket);
        this.warehouse = warehouse;
    }


    @Override
    protected void onLineReceived(String line) {

        String[] parts = line.split(" ");

        if (parts[0].equals("add")) {

            int id = Integer.parseInt(parts[1]);
            int quantity = Integer.parseInt(parts[2]);

            handleAdd(id, quantity);
        }

        if (parts[0].equals("pay")) {
            handlePay();
        }
    }

    @Override
    protected void onDisconnect() {

        for (Integer id : quantities.keySet()) {

            int reservedQuantity = quantities.get(id);

            int currentQuantity = warehouse.getQuantity(id);

            warehouse.setQuantity(
                    id,
                    currentQuantity + reservedQuantity
            );
        }

        quantities.clear();
        prices.clear();
        priceChangeConfirmed = false;
    }

    // metoda atomowa

    public synchronized void handleAdd(int id, int quality){
        int available = warehouse.getQuantities(id);

        if(available < quality){
            out.println("Not enough products.");
            return;
        }

        warehouse.setQuantity(id, available - quality);

        quantities.put(id, quantities.getOrDefault(id, 0) + quality);

        prices.put(id, warehouse.getPrice(id));

        out.println(warehouse.getPrice(id) * quality);
    }

    private void handlePay() {

        int total = 0;
        boolean priceChanged = false;

        for (Integer id : quantities.keySet()) {

            int oldPrice = prices.get(id);
            int currentPrice = warehouse.getPrice(id);

            if (oldPrice != currentPrice) {
                priceChanged = true;
            }

            total += currentPrice * quantities.get(id);
        }

        if (priceChanged && !priceChangeConfirmed) {

            priceChangeConfirmed = true;
            out.println("Prices changed. Send pay again to confirm.");

            return;
        }

        for (Integer id : quantities.keySet()) {

            int quantityInWarehouse = warehouse.getQuantity(id);

            try {
                warehouse.saveQuantityToDatabase(id, quantityInWarehouse);
            } catch (Exception e) {
                out.println("Database error.");
                return;
            }
        }

        quantities.clear();
        prices.clear();
        priceChangeConfirmed = false;

        out.println("Paid: " + total);
    }
}

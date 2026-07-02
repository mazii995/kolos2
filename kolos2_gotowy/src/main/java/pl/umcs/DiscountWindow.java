package pl.umcs;

import javax.swing.*;
import java.awt.*;

public class DiscountWindow extends JFrame {
    private final JComboBox<String> productCombo;
    private final JSpinner discountSpinner;
    private final Warehouse warehouse;

    public DiscountWindow(Warehouse warehouse) {
        this.warehouse = warehouse;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        productCombo = new JComboBox<>();

        for(Product product : warehouse.getProducts()){
            productCombo.addItem(product.name());
        }

        discountSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        discountSpinner.setPreferredSize(new Dimension(60, 25));

        JButton discountButton = new JButton("Discount");
        discountButton.addActionListener(e -> applyDiscount());

        add(new JLabel("product:"));
        add(productCombo);
        add(new JLabel("discount (%):"));
        add(discountSpinner);
        add(discountButton);

        pack();
        setLocationRelativeTo(null);
    }

    private void applyDiscount() {
        int percent = (Integer) discountSpinner.getValue();
        String productName = (String) productCombo.getSelectedItem();

        for (Product product : warehouse.getProducts()){
            if(product.name().equals(productName)){
                warehouse.setDiscount(
                        product.id(),
                        percent
                );

                break;
            }
        }

        String msg = "The discount on " + product + " is set to " + percent + "%.";
        JOptionPane.showMessageDialog(this, msg);
    }
}

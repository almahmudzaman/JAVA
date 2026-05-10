import javax.swing.*;
import java.awt.*;

public class ShoppingCart {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Shopping Cart");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        JLabel productLabel = new JLabel("Product Details:");
        productLabel.setBounds(10, 20, 80, 25);
        panel.add(productLabel);

        JTextField productText = new JTextField(20);
        productText.setBounds(100, 20, 165, 25);
        panel.add(productText);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(10, 50, 80, 25);
        panel.add(quantityLabel);

        JTextField quantityText = new JTextField(20);
        quantityText.setBounds(100, 50, 165, 25);
        panel.add(quantityText);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(10, 80, 80, 25);
        panel.add(priceLabel);

        JTextField priceText = new JTextField(20);
        priceText.setBounds(100, 80, 165, 25);
        panel.add(priceText);

        JButton removeButton = new JButton("Remove");
        removeButton.setBounds(10, 110, 80, 25);
        panel.add(removeButton);

        JButton saveButton = new JButton("Save for Later");
        saveButton.setBounds(100, 110, 120, 25);
        panel.add(saveButton);

        JLabel shippingLabel = new JLabel("Shipping Details:");
        shippingLabel.setBounds(10, 140, 100, 25);
        panel.add(shippingLabel);

        JTextField shippingText = new JTextField(20);
        shippingText.setBounds(120, 140, 165, 25);
        panel.add(shippingText);

        JLabel totalLabel = new JLabel("Total Cost:");
        totalLabel.setBounds(10, 170, 80, 25);
        panel.add(totalLabel);

        JTextField totalText = new JTextField(20);
        totalText.setBounds(100, 170, 165, 25);
        panel.add(totalText);

        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setBounds(10, 200, 100, 25);
        panel.add(checkoutButton);
    }
}

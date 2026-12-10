import javax.swing.*;  
import java.awt.*;  
import java.awt.event.ActionEvent;  
import java.awt.event.ActionListener;  
import java.util.HashMap;  
import java.util.Map;  

public class EcommerceApp extends JFrame {  
    private JComboBox<String> productComboBox;  
    private DefaultListModel<String> cartListModel;  
    private JList<String> cartList;  
    private JLabel totalLabel;  
    private double totalPrice;  

    // A map to store product names and corresponding prices  
    private final Map<String, Double> productPrices;  

    public EcommerceApp() {  
        // Initialize the product prices  
        productPrices = new HashMap<>();  
        productPrices.put("Laptop - $800", 800.0);  
        productPrices.put("Smartphone - $600", 600.0);  
        productPrices.put("Headphones - $150", 150.0);  
        productPrices.put("Smartwatch - $250", 250.0);  

        // Frame settings  
        setTitle("E-commerce Application");  
        setSize(400, 400);  
        setDefaultCloseOperation(EXIT_ON_CLOSE);  
        setLayout(new GridLayout(5, 1));  

        // Dropdown for selecting products  
        productComboBox = new JComboBox<>(productPrices.keySet().toArray(new String[0]));  
        add(new JLabel("Select a product:"));  
        add(productComboBox);  

        // Cart list with a scroll pane  
        cartListModel = new DefaultListModel<>();  
        cartList = new JList<>(cartListModel);  
        JScrollPane cartScrollPane = new JScrollPane(cartList);  
        add(cartScrollPane);  

        // Label to display total price  
        totalLabel = new JLabel("Total Price: $0.0");  
        add(totalLabel);  

        // Control buttons  
        JPanel buttonPanel = new JPanel();  
        JButton addButton = new JButton("Add to Cart");  
        JButton removeButton = new JButton("Remove from Cart");  
        JButton checkoutButton = new JButton("Checkout");  

        // Button action listeners  
        addButton.addActionListener(new ActionListener() {  
            @Override  
            public void actionPerformed(ActionEvent e) {  
                String selectedProduct = (String) productComboBox.getSelectedItem();  
                if (selectedProduct != null) {  
                    cartListModel.addElement(selectedProduct); // Add product to cart  
                    totalPrice += productPrices.get(selectedProduct); // Update total price  
                    updateTotalPrice(); // Refresh total price display  
                }  
            }  
        });  

        removeButton.addActionListener(new ActionListener() {  
            @Override  
            public void actionPerformed(ActionEvent e) {  
                String selectedCartItem = cartList.getSelectedValue();  
                if (selectedCartItem != null) {  
                    cartListModel.removeElement(selectedCartItem); // Remove selected product  
                    totalPrice -= productPrices.get(selectedCartItem); // Update total price  
                    updateTotalPrice(); // Refresh total price display  
                } else {  
                    JOptionPane.showMessageDialog(EcommerceApp.this, "Please select an item to remove.", "Warning", JOptionPane.WARNING_MESSAGE);  
                }  
            }  
        });  

        checkoutButton.addActionListener(new ActionListener() {  
            @Override  
            public void actionPerformed(ActionEvent e) {  
                if (cartListModel.isEmpty()) {  
                    JOptionPane.showMessageDialog(EcommerceApp.this, "Your cart is empty!", "Warning", JOptionPane.WARNING_MESSAGE);  
                } else {  
                    StringBuilder message = new StringBuilder("You have checked out the following items:\n");  
                    for (int i = 0; i < cartListModel.size(); i++) {  
                        message.append("- ").append(cartListModel.get(i)).append("\n");  
                    }  
                    message.append("Total Price: $").append(String.format("%.2f", totalPrice));  
                    JOptionPane.showMessageDialog(EcommerceApp.this, message.toString(), "Checkout", JOptionPane.INFORMATION_MESSAGE);  
                    // Clear cart after checkout  
                    cartListModel.clear();  
                    totalPrice = 0; // Reset total price  
                    updateTotalPrice(); // Refresh total price display  
                }  
            }  
        });  

        buttonPanel.add(addButton);  
        buttonPanel.add(removeButton);  
        buttonPanel.add(checkoutButton);  
        add(buttonPanel);  
    }  

    // Method to update and display total price  
    private void updateTotalPrice() {  
        totalLabel.setText("Total Price: $" + String.format("%.2f", totalPrice));  
    }  

    public static void main(String[] args) {  
        SwingUtilities.invokeLater(() -> {  
            EcommerceApp app = new EcommerceApp(); // Create instance of the app  
            app.setVisible(true); // Make the window visible  
        });  
    }  
}
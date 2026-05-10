/*import javax.swing.*;
import java.awt.*;

public class ProductFrame extends JFrame {
    public ProductFrame() {
        setTitle("Product Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(220,80);
		
		setLayout(null);
		getContentPane().setBackground(Color.black);
		
        // Create a panel for the product
        JPanel productPanel = new JPanel();
        productPanel.setBounds(20, 70, 460, 250);
        productPanel.setBackground(Color.WHITE);
        productPanel.setLayout(new BorderLayout());

        // Create a label for the image
        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(10, 15, 300, 250);
        // TODO: Set the image icon of the label
         imageLabel.setIcon(new ImageIcon("ProductFrame.jpeg"));

        // Create a label for the text
        JLabel textLabel = new JLabel("<html><b><big>Lenovo IdeaPad 7s</big></b><br>Processor Type - Intel Celeron<br>Generation - Not Applicable<br>Display Size (Inch) - 10.1<br>RAM - 4GB<br>Storage - 128GB eMMC<br>Graphics Memory - Shared</html>");
        textLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		textLabel.setBounds(290, 20, 160, 250);
        textLabel.setHorizontalAlignment(JLabel.CENTER);

        // Add the image and text to the product panel
        productPanel.add(imageLabel, BorderLayout.WEST);
        productPanel.add(textLabel, BorderLayout.EAST);

        // Add the product panel to the frame
        add(productPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ProductFrame();
    }
}
*/
/*
import javax.swing.*;
import java.awt.*;

public class ProductFrame extends JFrame {
    public ProductFrame() {
        setTitle("Product Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(220,80);
		
		setLayout(null);
		getContentPane().setBackground(Color.black);
		
        // Create a panel for the product
        JPanel productPanel = new JPanel();
        productPanel.setBounds(20, 70, 460, 300);
        productPanel.setBackground(Color.YELLOW);
        productPanel.setLayout(new BorderLayout());

        // Create a label for the image
        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(10, 15, 300, 300);
        // TODO: Set the image icon of the label
        imageLabel.setIcon(new ImageIcon("rsz_dd.jpg"));

        // Create a label for the text
        JLabel textLabel = new JLabel("<html><b><big>HP Envy 13</big></b><br> *Processor: Core i7 11th Generation<br> *Ram: 16GB (Upgrade-able)<br> *SSD 512GB (Upgrade-able)<br>*Display: LED 15.5 inches<br> *Wifi & Webcams<br> *Battery: 5 to 6 hours<br> *OS: Window 11<br> *3 year warranty<br> *Touch screen</html>");
		textLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		textLabel.setBounds(310, 20, 160, 300);
        textLabel.setHorizontalAlignment(JLabel.CENTER);

        // Create buttons
        JButton cartButton = new JButton("Cart");
        JButton orderButton = new JButton("Order Now");

        // Create a panel for the buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(cartButton);
        buttonPanel.add(orderButton);

        // Create a panel for the image and text
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(imageLabel, BorderLayout.WEST);
        contentPanel.add(textLabel, BorderLayout.CENTER);

        // Add the content and buttons to the product panel
        productPanel.add(contentPanel, BorderLayout.CENTER);
        productPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add the product panel to the frame
        add(productPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ProductFrame();
    }
}*/

/*("<html><b><big>HP Envy 13</big></b><br>*Processor: Core i7 11th Generation<br> *Ram: 16GB (Upgrade-able)<br>*SSD 512GB (Upgrade-able)<br>*Display: LED 15.5 inches<br> *Wifi & Webca<br> *ms<br> *Battery: 5 to 6 hours<br> *OS: Window 11<br> *3 year warranty<br> *Touch screen</html>");*/
/*

import javax.swing.*;
import java.awt.*;

public class ProductFrame extends JFrame {
    public ProductFrame() {
        setTitle("Product Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(220,80);

        // Create four product panels
        add(createProductPanel("path_to_your_image1", "Product 1 details"));
        add(createProductPanel("path_to_your_image2", "Product 2 details"));
        add(createProductPanel("path_to_your_image3", "Product 3 details"));
        add(createProductPanel("path_to_your_image4", "Product 4 details"));

        setVisible(true);
    }

    private JPanel createProductPanel(String imagePath, String productDetails) {
        // Create a panel for the product
        JPanel productPanel = new JPanel();
        productPanel.setPreferredSize(new Dimension(450, 320));
        productPanel.setBackground(Color.WHITE);
        productPanel.setLayout(new BorderLayout());

        // Create a label for the image
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300, 300));
        // Set the image icon of the label
        imageLabel.setIcon(new ImageIcon(imagePath));

        // Create a label for the text
        JLabel textLabel = new JLabel(productDetails);
        textLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        textLabel.setHorizontalAlignment(JLabel.CENTER);

        // Add the image and text to the product panel
        productPanel.add(imageLabel, BorderLayout.WEST);
        productPanel.add(textLabel, BorderLayout.EAST);

        return productPanel;
    }

    public static void main(String[] args) {
        new ProductFrame();
    }
}
*/
import javax.swing.*;
import java.awt.*;

public class ProductFrame extends JFrame {
    public ProductFrame() {
        setTitle("Product Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(220,80);

        // Create a JPanel with a vertical BoxLayout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.white);

        // Create four panels for the products
        for (int i = 0; i < 4; i++) {
            JPanel productPanel = new JPanel();
            productPanel.setPreferredSize(new Dimension(470, 360));
            productPanel.setBackground(Color.WHITE);
            productPanel.setLayout(null);

            // Create a label for the image
            JLabel imageLabel = new JLabel();
            imageLabel.setBounds(10, 15, 300, 300);
            imageLabel.setIcon(new ImageIcon("rsz_dd" + i + ".jpg"));
            imageLabel.setBorder(BorderFactory.createLineBorder(Color.black, 5));

            String text = "<html><b><big>Product " + (i + 1) + "</big></b><br> *Details here</html>";
            if (i == 3) {
                text = "<html><b><big>MACKBOOK AIR M2</big></b><br> * Brand: Apple <br> * Product Id: 33.01.006.1762 <br> *Processor: 11th Generation<br> *Ram: 8GB (Upgrade-able)<br> *SSD: 512GB (Upgrade-able)<br>*Display: LED 14.5 inches<br> *Wifi, Touchpad, Finger Print Sensor, Dedicated Graphics & Webcam<br> *Battery: 5 to 6 hours <br> *Weight (kg): 1.58 <br> *Colours: Black <br> *3 year warranty<br> <big>Price: 1,65,000</big></html>";
            }

            // Create a label for the text
            JLabel textLabel = new JLabel(text);
            textLabel.setFont(new Font("Arial", Font.PLAIN, 10));
            textLabel.setBounds(315, 15, 150, 300);
            textLabel.setHorizontalAlignment(JLabel.CENTER);
            textLabel.setBorder(BorderFactory.createLineBorder(Color.blue, 1));

            // Create buttons
            JButton cartButton = new JButton("Cart");
            JButton orderButton = new JButton("Order Now");

            // Create a panel for the buttons
            JPanel buttonPanel = new JPanel();
            buttonPanel.setBounds(10, 315, 455, 35);
            buttonPanel.add(cartButton);
            buttonPanel.add(orderButton);

            // Add the image, text, and buttons to the product panel
            productPanel.add(imageLabel);
            productPanel.add(textLabel);
            productPanel.add(buttonPanel);

            // Add the product panel to the main panel
            mainPanel.add(productPanel);
        }

        // Create a JScrollPane and add the main panel to it
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Add the scroll pane to the frame
        add(scrollPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ProductFrame();
    }
}


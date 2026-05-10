package java_project;
/*import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyCarousel extends JPanel implements ActionListener {
    private int currentIndex = 0;
    private final JLabel[] products;
    private final Timer timer;

    public MyCarousel() {
        setLayout(null);
        setBackground(Color.WHITE);

        // Create an array of products
        products = new JLabel[5];

        // Use a for loop to create and add the products to the panel
        for (int i = 0; i < products.length; i++) {
          products[i] = new JLabel(new ImageIcon("C:\\\\JAVA\\\\java_Project\\\\src\\\\product" + (i + 1) + ".jpg")); // Load the image from a file
          products[i].setBounds(0, 0, 400, 200);
          products[i].setVisible(false);
          add(products[i]);
        }

        // Set the first product to be visible
        products[currentIndex].setVisible(true);

        // Create a timer that changes the products displayed in the panel at regular intervals
        timer = new Timer(3000, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Hide the current product
        products[currentIndex].setVisible(false);

        // Move to the next product
        currentIndex = (currentIndex + 1) % products.length;

        // Show the next product
        products[currentIndex].setVisible(true);
    }
}


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyCarousel extends JPanel implements ActionListener {
    private int currentIndex = 0;
    private final JLabel[] products;
    private final Timer timer;

    public MyCarousel() {
        setLayout(new BorderLayout(10, 10)); // use BorderLayout with 10 pixels of horizontal and vertical gap
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // add 10 pixels of padding to the panel

        // Create an array of products
        products = new JLabel[5];

        // Use a for loop to create and add the products to the panel
        for (int i = 0; i < products.length; i++) {
          products[i] = new JLabel(new ImageIcon("res/product" + (i + 1) + ".jpg")); // Load the image from the res folder
          products[i].setVisible(false);
          products[i].setHorizontalAlignment(SwingConstants.CENTER); // center the label horizontally
          products[i].setVerticalAlignment(SwingConstants.CENTER); // center the label vertically
          products[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); // add a 2-pixel black border to the label
          add(products[i], BorderLayout.CENTER); // add the label to the center of the panel
        }

        // Set the first product to be visible
        products[currentIndex].setVisible(true);

        // Create a timer that changes the products displayed in the panel at regular intervals
        timer = new Timer(3000, this); // use javax.swing.Timer with 3000 milliseconds of delay
        timer.setInitialDelay(0); // start the timer immediately
        timer.setRepeats(true); // repeat the timer indefinitely
        timer.start(); // start the timer
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Hide the current product
        products[currentIndex].setVisible(false);

        // Move to the next product
        currentIndex = (currentIndex + 1) % products.length;

        // Show the next product
        products[currentIndex].setVisible(true);
    }
}
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyCarousel extends JPanel implements ActionListener {
    private int currentIndex = 0;
    private final JLabel label;
    private final Timer timer;
    private final String[] images = {"image1.jpeg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};

    public MyCarousel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Create a label with the first image
        label = new JLabel(new ImageIcon(images[currentIndex]));
        label.setPreferredSize(new Dimension(800, 350)); // Set the preferred size of the label to 400 by 200
        label.setHorizontalAlignment(SwingConstants.CENTER); // Center the label horizontally
        label.setVerticalAlignment(SwingConstants.CENTER); // Center the label vertically

        // Add the label to the center of the panel
        add(label, BorderLayout.CENTER);

        // Create a timer that changes the label icon at regular intervals
        timer = new Timer(3000, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move to the next image
        currentIndex = (currentIndex + 1) % images.length;

        // Set the label icon to the next image
        label.setIcon(new ImageIcon(images[currentIndex]));
    }
}

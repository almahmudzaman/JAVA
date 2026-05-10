/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_project;

/**
 *
 * @author Sourav
 */
import java.awt.*;
import javax.swing.*;

public class CarouselDemo extends JFrame {

    // The images to display in the carousel
    private final String[] images = {"image1.jpg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};

    public CarouselDemo() {
        // Create the JFrame and set its layout to BorderLayout
        super("Carousel Demo");
        setLayout(new BorderLayout());

        // Create the JPanel to contain the images and set its layout to BoxLayout
        JPanel carouselPanel = new JPanel();
        carouselPanel.setLayout(new BoxLayout(carouselPanel, BoxLayout.X_AXIS));

        // Add the images to the JPanel using JLabels
        for (String image : images) {
            JLabel label = new JLabel(new ImageIcon(image));
            label.setPreferredSize(new Dimension(200, 200)); // Set the preferred size of each image
            label.setAlignmentY(CENTER_ALIGNMENT); // Align the images vertically
            carouselPanel.add(label);
        }

        // Create the JScrollPane to wrap the JPanel and enable scrolling
        JScrollPane scrollPane = new JScrollPane(carouselPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS); // Set the horizontal scroll bar policy to always
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); // Set the vertical scroll bar policy to never
        scrollPane.setPreferredSize(new Dimension(600, 250)); // Set the preferred size of the scroll pane

        // Add the JScrollPane to the center of the JFrame
        add(scrollPane, BorderLayout.CENTER);

        // Optionally, add some buttons or indicators to the north or south of the JFrame to control the scrolling or navigation of the carousel
        // ...

        // Pack and display the JFrame
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CarouselDemo();
    }
}

import javax.swing.*;
import java.awt.*;
import java.util.Hashtable;

public class BulletPointExample extends JFrame {

    public BulletPointExample() {
        // Set the title of the frame
        setTitle("My Bullet Points");

        // Set the size of the frame
        setSize(1000, 700);

        // Set the layout of the frame to border layout
        setLayout(new BorderLayout());

        // Create an array of image icons for the carousel
        ImageIcon[] images = {
                new ImageIcon("res/image1.jpg"),
                new ImageIcon("res/image2.jpg"),
                new ImageIcon("res/image3.jpg"),
                new ImageIcon("res/image4.jpg")
        };

        // Create a slider object with horizontal orientation and values from 0 to 3
        JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 3, 0);

        // Set the major tick spacing to 1
        slider.setMajorTickSpacing(1);

        // Set the paint ticks and labels to true
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);

        // Create a custom label table for the slider
        Hashtable<Integer, JLabel> labelTable = new Hashtable<>();

        // Loop through the images and add them as labels to the table
        for (int i = 0; i < images.length; i++) {
            // Create a label with the image icon
            JLabel label = new JLabel(images[i]);

            // Set the horizontal alignment to center
            label.setHorizontalAlignment(JLabel.CENTER);

            // Add the label to the table with the corresponding value
            labelTable.put(i, label);
        }

        // Set the label table to the slider
        slider.setLabelTable(labelTable);

        // Add the slider to the north region of the frame
        add(slider, BorderLayout.NORTH);

        // Create a panel object with card layout
        JPanel panel = new JPanel(new CardLayout());

        // Loop through the images and add them as cards to the panel
        for (int i = 0; i < images.length; i++) {
            // Create a label with the image icon
            JLabel label = new JLabel(images[i]);

            // Set the horizontal and vertical alignment to center
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setVerticalAlignment(JLabel.CENTER);

            // Add the label to the panel with a string identifier
            panel.add(label, String.valueOf(i));
        }

        // Add the panel to the center region of the frame
        add(panel, BorderLayout.CENTER);

        // Create a panel object for the bullet points
        JPanel bulletPanel = new JPanel();

        // Set the layout of the bullet panel to flow layout
        bulletPanel.setLayout(new FlowLayout());

        // Create an array of image icons for the bullet points
        ImageIcon[] bullets = {
                new ImageIcon("res/bullet1.png"),
                new ImageIcon("res/bullet2.png"),
                new ImageIcon("res/bullet3.png"),
                new ImageIcon("res/bullet4.png")
        };

        // Create an array of labels for the bullet points
        JLabel[] bulletLabels = new JLabel[bullets.length];

        // Loop through the bullets and create labels for them
        for (int i = 0; i < bullets.length; i++) {
            // Create a label with the bullet icon
            bulletLabels[i] = new JLabel(bullets[i]);

            // Add the label to the bullet panel
            bulletPanel.add(bulletLabels[i]);
        }

        // Create an image icon for the next button
        ImageIcon nextIcon = new ImageIcon("res/next.png");

        // Create a button with the next icon
        JButton nextButton = new JButton(nextIcon);

        // Add the next button to the bullet panel
        bulletPanel.add(nextButton);

        // Create an image icon for the previous button
        ImageIcon prevIcon = new ImageIcon("res/prev.png");

        // Create a button with the previous icon
        JButton prevButton = new JButton(prevIcon);

        // Add the previous button to the bullet panel
        bulletPanel.add(prevButton);

        // Add the bullet panel to the south region of the frame
        add(bulletPanel, BorderLayout.SOUTH);

        // Add a change listener to the slider
        slider.addChangeListener(e -> {
            // Get the source of the event
            JSlider source = (JSlider) e.getSource();

            // Get the current value of the slider
            int value = source.getValue();

            // Get the card layout of the panel
            CardLayout layout = (CardLayout) panel.getLayout();

            // Show the card with the corresponding value
            layout.show(panel, String.valueOf(value));

            // Loop through the bullet labels and change their icons
            for (int i = 0; i < bulletLabels.length; i++) {
                // If the value matches the index, use the selected bullet icon
                if (value == i) {
                    bulletLabels[i].setIcon(bullets[i + bullets.length / 2]);
                }
                // Otherwise, use the unselected bullet icon
                else {
                    bulletLabels[i].setIcon(bullets[i]);
                }
            }
        });

        // Add an action listener to the next button
        nextButton.addActionListener(e -> {
            // Get the current value of the slider
            int value = slider.getValue();

            // Increment the value by 1
            value++;

            // If the value exceeds the maximum, wrap it to 0
            if (value > slider.getMaximum()) {
                value = 0;
            }

            // Set the value of the slider
            slider.setValue(value);
        });

        // Add an action listener to the previous button
        prevButton.addActionListener(e -> {
            // Get the current value of the slider
            int value = slider.getValue();

            // Decrement the value by 1
            value--;

            // If the value is less than the minimum, wrap it to the maximum
            if (value < slider.getMinimum()) {
                value = slider.getMaximum();
            }

            // Set the value of the slider
            slider.setValue(value);
        });

        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create an instance of the frame
        new BulletPointExample();
    }
}

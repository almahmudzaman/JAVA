/*import javax.swing.*;
import java.awt.*;

public class ImageButton extends JFrame {

    public ImageButton() {
        // Create a new frame
        super("Image Button Example");
        // Set the size of the frame
        setSize(300, 200);
        // Set the layout of the frame
        setLayout(new FlowLayout());
        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a new button with an image icon
        JButton button = new JButton(new ImageIcon("laptop.jpg")); // Change the image file name here
        // Set the text of the button above the image
        button.setVerticalTextPosition(SwingConstants.TOP);
        // Set the horizontal alignment of the text to center
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        // Set the font of the text to bold
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        // Set the text of the button to laptop
        button.setText("Laptop"); // Change the button name here

        // Add the button to the frame
        add(button);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create a new instance of the ImageButton class
        new ImageButton();
    }
}


import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageButton extends JFrame {

    public ImageButton() {
        // Create a new frame
        super("Image Button Example");
        // Set the size of the frame to 1000*700
        setSize(1000, 700);
        // Set the layout of the frame to null
        setLayout(null);
        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a new button with an image icon
        JButton button = new JButton();
        try {
            // Read the image from the file
            Image image = ImageIO.read(new File("laptop.jpg"));
            // Resize the image to 300*200 pixels
            Image scaledImage = image.getScaledInstance(300, 200, Image.SCALE_SMOOTH);
            // Create an image icon from the scaled image
            ImageIcon icon = new ImageIcon(scaledImage);
            // Set the icon of the button
            button.setIcon(icon);
        } catch (Exception e) {
            // Handle the exception
            e.printStackTrace();
        }
        // Set the text of the button to laptop
        button.setText("Laptop");
        // Set the text of the button above the image
        button.setVerticalTextPosition(SwingConstants.TOP);
        // Set the horizontal alignment of the text to center
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        // Set the font of the text to bold
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        // Set the bounds of the button to (50,480,300,200)
        button.setBounds(50, 420, 300, 200);
        // Set the border of the button to null
        button.setBorder(null);
        // Set the content area of the button to false
        button.setContentAreaFilled(false);

        // Add the button to the frame
        add(button);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create a new instance of the ImageButton class
        new ImageButton();
    }
}

import javax.swing.*;
import java.awt.*;

public class ImageButton extends JFrame {

    public ImageButton() {
        // Create a new frame
        super("Image Button Example");
        // Set the size of the frame to 1000*700
        setSize(1000, 700);
        // Set the layout of the frame to null
        setLayout(null);
        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a new button with an image icon
        JButton button = new JButton(new ImageIcon("laptop.jpg")); // Change the image file name here
        // Set the text of the button above the image
        button.setVerticalTextPosition(SwingConstants.TOP);
        // Set the horizontal alignment of the text to center
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        // Set the font of the text to bold
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        // Set the text of the button to laptop
        button.setText("Laptop"); // Change the button name here
        // Set the bounds of the button to (50, 420, 300, 200)
        button.setBounds(50, 460, 285, 190);

        // Add the button to the frame
        add(button);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create a new instance of the ImageButton class
        new ImageButton();
    }
}

*/

import javax.swing.*;
import java.awt.*;
/*import java.io.File;
import javax.imageio.ImageIO;

public class ImageButton extends JFrame {

    public ImageButton() {
        // Create a new frame
        super("Image Button Example");
        // Set the size of the frame to 1000*700
        setSize(1000, 700);
        // Set the layout of the frame to null
        setLayout(null);
        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a new button with an image icon
        JButton button = new JButton();
        try {
            // Read the image from the file
            Image image = ImageIO.read(new File("laptop.jpg"));
            // Resize the image to 270*180 pixels
            Image scaledImage = image.getScaledInstance(270, 180, Image.SCALE_SMOOTH);
            // Create an image icon from the scaled image
            ImageIcon icon = new ImageIcon(scaledImage);
            // Set the icon of the button
            button.setIcon(icon);
        } catch (Exception e) {
            // Handle the exception
            e.printStackTrace();
        }
        // Set the text of the button to laptop
        button.setText("Laptop");
        // Set the text of the button above the image
        button.setVerticalTextPosition(SwingConstants.TOP);
        // Set the horizontal alignment of the text to center
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        // Set the font of the text to bold
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        // Set the bounds of the button to (50, 420, 300, 200)
        button.setBounds(50, 420, 300, 200);
        // Set the border of the button to null
        button.setBorder(null);
        // Set the content area of the button to false
        button.setContentAreaFilled(false);

        // Add the button to the frame
        add(button);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create a new instance of the ImageButton class
        new ImageButton();
    }
}



// Create a class for creating an image button
public class ImageButton extends JFrame {

    public ImageButton() {
        // Create a new frame
        super("Image Button Example");
        // Set the size of the frame to 1000*700
        setSize(1000, 700);
        // Set the layout of the frame to null
        setLayout(null);
        // Set the default close operation of the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a new button
        JButton button = new JButton();
        // Use the ImageResizer class to resize the image and set the icon of the button
        button.setIcon(ImageResizer.resizeImage("laptop.jpg", 270, 180));
        // Set the text of the button to laptop
        button.setText("Laptop");
        // Set the text of the button above the image
        button.setVerticalTextPosition(SwingConstants.TOP);
        // Set the horizontal alignment of the text to center
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        // Set the font of the text to bold
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        // Set the bounds of the button to (50, 420, 300, 200)
        button.setBounds(50, 420, 300, 200);
        // Set the border of the button to null
        button.setBorder(null);
        // Set the content area of the button to false
        button.setContentAreaFilled(false);

        // Add the button to the frame
        add(button);

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // Create a new instance of the ImageButton class
        new ImageButton();
    }
}
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ImageButton extends JFrame implements ActionListener {
    private JButton button;
    private JButton backButton;
    private JPanel mainPanel;
    private JPanel firstPanel;
    private JPanel secondPanel;
    private CardLayout cardLayout;

    public ImageButton() {
        super("Image Button Example");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        button = new JButton();
        button.setIcon(ImageResizer.resizeImage("laptop.jpg", 270, 180));
        button.setText("Laptop");
        button.setVerticalTextPosition(SwingConstants.TOP);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setFont(button.getFont().deriveFont(Font.BOLD));
        button.setBounds(50, 420, 300, 200);
        button.setBorder(null);
        button.setContentAreaFilled(false);
        button.addActionListener(this);

        backButton = new JButton("Back");
        backButton.setBounds(50, 50, 100, 50);
        backButton.addActionListener(this);

        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);

        firstPanel = new JPanel();
        firstPanel.setLayout(null);
        firstPanel.add(button);

        secondPanel = new JPanel();
        secondPanel.setLayout(null);
        secondPanel.add(backButton);

        mainPanel.add(firstPanel, "First");
        mainPanel.add(secondPanel, "Second");

        add(mainPanel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            cardLayout.show(mainPanel, "Second");
        } else if (e.getSource() == backButton) {
            cardLayout.show(mainPanel, "First");
        }
    }

    public static void main(String[] args) {
        new ImageButton();
    }
}

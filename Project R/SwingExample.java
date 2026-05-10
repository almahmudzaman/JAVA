import javax.swing.*;
import java.awt.*;

public class SwingExample {

    public static void main(String[] args) {

        // Create a frame object
        JFrame frame = new JFrame();

        // Set the title of the frame
        frame.setTitle("Swing Example");

        // Set the size of the frame
        frame.setSize(400, 300);

        // Set the layout of the frame to flow layout
        frame.setLayout(new FlowLayout());

        // Create a label object
        JLabel label = new JLabel("Hello, this is a label");

        // Set the font and color of the label
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setForeground(Color.BLUE);

        // Create a button object
        JButton button = new JButton("Click me");

        // Set the background and foreground color of the button
        button.setBackground(Color.GREEN);
        button.setForeground(Color.WHITE);

        // Add the label and the button to the frame
        frame.add(label);
        frame.add(button);

        // Set the default close operation of the frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make the frame visible
        frame.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;

public class FrameExample {

    public static void main(String[] args) {
        // Create a frame and set its title, size, location, and default close operation
        JFrame frame = new JFrame("4matTech");
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel and set its layout to BorderLayout
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create a label and set its text to "4matTech"
        JLabel label = new JLabel("4matTech");
        // Add the label to the panel at the BorderLayout.NORTH position
        panel.add(label, BorderLayout.NORTH);

        // Create a text field and set its preferred size
        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(100, 20));
        // Add the text field to the panel at the BorderLayout.EAST position
        panel.add(textField, BorderLayout.EAST);

        // Create a button and set its text to "Search in 4matTech"
        JButton button = new JButton("Search in 4matTech");
        // Add the button to the panel at the BorderLayout.EAST position, next to the text field
        panel.add(button, BorderLayout.EAST);

        // Create a menu bar and add three menu objects to it, with the texts "PHONES", "LAPTOP", and "ACCESSORIES"
        JMenuBar menuBar = new JMenuBar();
        JMenu menu1 = new JMenu("PHONES");
        JMenu menu2 = new JMenu("LAPTOP");
        JMenu menu3 = new JMenu("ACCESSORIES");
        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);
        // Add the menu bar to the panel at the BorderLayout.CENTER position
        panel.add(menuBar, BorderLayout.CENTER);

        // Create another panel and set its layout to FlowLayout
        JPanel panel2 = new JPanel();
        panel2.setLayout(new FlowLayout());
        // This panel can be used to display a banner, a slider, or a featured product
        // Add the panel to the panel at the BorderLayout.SOUTH position
        panel.add(panel2, BorderLayout.SOUTH);

        // Add the panel to the frame and make the frame visible
        frame.add(panel);
        frame.setVisible(true);
    }
}

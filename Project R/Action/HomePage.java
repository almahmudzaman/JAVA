import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePage extends JFrame {
    public HomePage() {
        // Set the title of the JFrame
        this.setTitle("HomePage");

        // Set the size of the JFrame
        this.setSize(300, 200);

        // Set the default close operation
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a JPanel
        JPanel panel = new JPanel();

        // Create three buttons
        JButton button1 = new JButton("Laptop");
        JButton button2 = new JButton("Mobile");
        JButton button3 = new JButton("ACCESSORIES");

        // Add action listeners to the buttons
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the Accessories frame
                dispose();
                // Open the Laptop frame
                new Laptop().setVisible(true);
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the Accessories frame
                dispose();
                // Open the Mobile frame
                new Mobile().setVisible(true);
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the Accessories frame
                dispose();
                // Open the ACCESSORIES frame
                new Accessories().setVisible(true);
            }
        });

        // Add the buttons to the panel
        panel.add(button1);
        panel.add(button2);
        panel.add(button3);

        // Add the panel to the frame
        this.add(panel);
    }
}

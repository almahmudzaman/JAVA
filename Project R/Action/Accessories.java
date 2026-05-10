import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Accessories extends JFrame {
    public Accessories() {
        // Set the title of the JFrame
        this.setTitle("Accessories");

        // Set the size of the JFrame
        this.setSize(300, 200);

        // Set the default close operation
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a JPanel
        JPanel panel = new JPanel();

        // Create a back button
        JButton backButton = new JButton("Back");

        // Add an ActionListener to the back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the Accessories frame
                dispose();

                // Open the Home Page
                new HomePage().setVisible(true);
            }
        });

        // Add the back button to the panel
        panel.add(backButton);

        // Add the panel to the frame
        this.add(panel);

        // Make the frame visible
        this.setVisible(true);
    }
}

import java.awt.*;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class carousel extends JPanel { // Extend JPanel instead of JFrame

    private String[] images;

    public carousel(String[] images) { // Take a String array of image names as a parameter
        //super("Carousel Demo"); // Remove the JFrame-related code
        //setLayout(new BorderLayout());
        this.images = images; // Assign the images to the class field

        JPanel carouselPanel = new JPanel();
        carouselPanel.setLayout(new BoxLayout(carouselPanel, BoxLayout.X_AXIS));

        for (String image : images) {
            JLabel label = new JLabel(new ImageIcon(image));
            label.setPreferredSize(new Dimension(1000, 700)); // Set the preferred size of the label to 1000 by 700
            label.setAlignmentY(CENTER_ALIGNMENT);
            carouselPanel.add(label);
        }

        JScrollPane scrollPane = new JScrollPane(carouselPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setPreferredSize(new Dimension(1000, 700)); // Set the preferred size of the scrollPane to 1000 by 700

        //add(scrollPane, BorderLayout.CENTER); // Add the scrollPane to the JPanel instead of the JFrame
        add(scrollPane);

        Timer timer = new Timer(2000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int scrollPosition = scrollPane.getHorizontalScrollBar().getValue();

                int nextScrollPosition = scrollPosition + 1000; // Change the width of one image to 1000

                nextScrollPosition = nextScrollPosition % (1000 * images.length); // Change the width of one image to 1000

                scrollPane.getHorizontalScrollBar().setValue(nextScrollPosition);
            }
        });

        timer.start();
	}
}
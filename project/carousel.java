/*import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class carousel extends JFrame {

    private String[] images = {"image1.jpeg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};

    
    public carousel() {
        super("Carousel Demo");
        setLayout(new BorderLayout());

        JPanel carouselPanel = new JPanel();
        carouselPanel.setLayout(new BoxLayout(carouselPanel, BoxLayout.X_AXIS));

        for (String image : images) {
            JLabel label = new JLabel(new ImageIcon(image));
            label.setPreferredSize(new Dimension(800, 350)); 
            label.setAlignmentY(CENTER_ALIGNMENT);
            carouselPanel.add(label);
        }

        JScrollPane scrollPane = new JScrollPane(carouselPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setPreferredSize(new Dimension(800, 350));

        add(scrollPane, BorderLayout.CENTER);

        Timer timer = new Timer(2000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int scrollPosition = scrollPane.getHorizontalScrollBar().getValue();

                int nextScrollPosition = scrollPosition + 800; // Change the width of one image to 1000

                nextScrollPosition = nextScrollPosition % (800 * images.length);

                scrollPane.getHorizontalScrollBar().setValue(nextScrollPosition);
            }
        });

        timer.start();

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false); // Set the resizable property to false
        setSize(820, 390); // Set the preferred size of the frame to 1020 by 740 (adding some extra space for the title bar and the borders)
        setVisible(true);
    }
}
*/
package project; // At the top of both files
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

        //pack(); // Remove the JFrame-related code
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setLocationRelativeTo(null);s
        //setResizable(false); // Set the resizable property to false
        //setSize(1020, 740); // Set the preferred size of the frame to 1020 by 740 (adding some extra space for the title bar and the borders)
        //setVisible(true);
    }

    // Remove the main method
    /*
    public static void main(String[] args) {
        new carousel();
    }
    */
}

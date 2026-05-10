import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CarouselDemo extends JFrame {

    private String[] images = {"image1.jpeg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};

    public CarouselDemo() {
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

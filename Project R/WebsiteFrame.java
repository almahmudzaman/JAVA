import javax.swing.*;
import java.awt.*;

public class WebsiteFrame extends JFrame {
    public WebsiteFrame() {
        super("Website");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 1));

        Carousel carousel = new Carousel();
        add(carousel);

        // You can add another component to the lower half of the frame here
        // For example, a simple label:
        JLabel label = new JLabel("This is the lower half of the frame", SwingConstants.CENTER);
        add(label);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        WebsiteFrame websiteFrame = new WebsiteFrame();
    }
}

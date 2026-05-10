import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Carousel extends JPanel {
    private JPanel panel;
    private final JScrollPane scrollPane;
    private int currentIndex = 0;

    public Carousel() {
        super(new BorderLayout());
        panel = new JPanel(new GridLayout(1, 0));
        for (int i = 0; i < 3; i++) {
            JPanel contentPanel = new JPanel();
            contentPanel.setPreferredSize(new Dimension(1280, 720));
            
            ImageIcon imageIcon = new ImageIcon("path_to_image");
            JLabel imageLabel = new JLabel(imageIcon);
            contentPanel.add(imageLabel);
            panel.add(contentPanel);
        }

        scrollPane = new JScrollPane(panel);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        JButton prevButton = new JButton("<");
        prevButton.addActionListener((ActionEvent e) -> {
            currentIndex--;
            if (currentIndex < 0) {
                currentIndex = panel.getComponentCount() - 1;
            }
            Component component = panel.getComponent(currentIndex);
            Rectangle bounds = new Rectangle(component.getX(), component.getY(), 1, 1);
            panel.scrollRectToVisible(bounds);
        });

        JButton nextButton = new JButton(">");
        nextButton.addActionListener((ActionEvent e) -> {
            currentIndex++;
            if (currentIndex >= panel.getComponentCount()) {
                currentIndex = 0;
            }
            Component component = panel.getComponent(currentIndex);
            Rectangle bounds = new Rectangle(component.getX(), component.getY(), 1, 1);
            panel.scrollRectToVisible(bounds);
        });

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(prevButton, BorderLayout.WEST);
        buttonPanel.add(nextButton, BorderLayout.EAST);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}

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
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Carousel extends JPanel {
    private JPanel panel;
    private final JScrollPane scrollPane;
    private int currentIndex = 0;

    public Carousel() {
        super(new BorderLayout());
        panel = new JPanel(new GridLayout(1, 0));
        
        // Replace these with the paths to your images
        String[] imagePaths = {"path_to_image1", "path_to_image2", "path_to_image3", "path_to_image4", "path_to_image5", 
                               "path_to_image6", "path_to_image7", "path_to_image8", "path_to_image9", "path_to_image10"};

        for (int i = 0; i < 10; i++) {
            JPanel contentPanel = new JPanel();
            contentPanel.setPreferredSize(new Dimension(1280, 720));
            ImageIcon imageIcon = new ImageIcon(imagePaths[i]);
            JLabel imageLabel = new JLabel(imageIcon);
            contentPanel.add(imageLabel);
            panel.add(contentPanel);
        }

        // Rest of the code...
    }

    // Rest of the code...
}

import javax.swing.*;
import java.awt.*;

public class phone extends JFrame {
    public phone() {
        setTitle("Product Frame");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(220,80);
		
		setLayout(null);
		getContentPane().setBackground(Color.blue);
		
		JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.white);
		mainPanel.setBounds(50, 100, 900, 550);
		mainPanel.setLayout(new BorderLayout());

        // Create a panel for the product
        JPanel productPanel = new JPanel();
        productPanel.setLayout(null); // Set layout to null
        productPanel.setBackground(Color.WHITE);
		
		JLabel title = new JLabel("iphone");
		title.setForeground(Color.BLACK); // Set the text color to white
		title.setBounds(450, 5, 100, 40); // Set the position and size of the label
		title.setFont(new Font("Arial", Font.BOLD, 18));
        productPanel.add(title); // Add title to productPanel

        // Create a label for the image
        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(10, 50, 210, 400);
        // TODO: Set the image icon of the label
        imageLabel.setIcon(new ImageIcon("phone.jpg"));
        productPanel.add(imageLabel); // Add imageLabel to productPanel

        // Create a label for the text
        JLabel textLabel = new JLabel("<html><b>iPhone 13 Pro</b><br><b>Price:169999.00</b><br> *Super Retina XDR<br> *6.1 inch Display<br> *A15 Bionic chip</html>");
        textLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		textLabel.setBounds(10, 460, 210, 80);
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        productPanel.add(textLabel); // Add textLabel to productPanel

		// Create buttons
        JButton cartButton = new JButton("Cart");
        cartButton.setBounds(10, 550, 100, 30);
        productPanel.add(cartButton); // Add cartButton to productPanel

        // Add the product panel to the frame
        mainPanel.add(productPanel, BorderLayout.CENTER);
        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new phone();
    }
}

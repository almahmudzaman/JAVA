import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.swing.border.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class accessories extends JFrame {
    public accessories() {
        setTitle("accessories");
        setSize(1000, 700);
        setLocation(220,80);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a "Back" button
        JButton backButton = new JButton("Back");
        backButton.setBounds(50, 20, 90, 30); // Set position and size
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
			// Close the Laptop frame
                dispose();

                // Open the Home Page
                new homepage().setVisible(true);            }
        });
		
        // Create a headline
        JLabel headline = new JLabel("Welcome to accessories Section", SwingConstants.CENTER);
        headline.setFont(new Font("Lato", Font.BOLD, 24)); // Set font size and <style
        headline.setBounds(0, 0, 1000, 40); // Set position and size

        // Create a panel for the button and the headline
        JPanel panel = new JPanel();
        panel.setLayout(null); // Set layout to null for absolute positioning
        panel.setPreferredSize(new Dimension(1000, 3000)); // Set preferred size
        panel.add(backButton); // Add the button to the panel
        panel.add(headline); // Add the headline to the panel

        String[] titles = {"Casses", "Screen Protector", "Power Banks", "Speakers", "Headset"};

        // Create four new another panel
       
		
	for (int i = 0; i < 5; i++) 
	{
		JPanel anotherPanel = new JPanel();
		anotherPanel.setBounds(30, 80 + i*580 , 900, 560); // Set position and size
		Color lightBlue = new Color(37, 100, 192); // Create a light blue color 
		anotherPanel.setBackground(lightBlue); // Set background color to light blue       
		anotherPanel.setLayout(null); // Set layout to null for absolute positioning

		JLabel anotherTitle = new JLabel(titles[i], SwingConstants.CENTER);
		anotherTitle.setForeground(Color.WHITE); // Set text color to white
		anotherTitle.setFont(new Font("Lato", Font.BOLD, 24)); // Set font size and <style
		anotherTitle.setBounds(0, 0, 920, 40); // Set position and size
		anotherPanel.add(anotherTitle); // Add the title to the another panel

			String[][] imageNames = {
						{"./image/Golden Field 8701.jpg", "./image/XIGMATEK-Astro EN40858.jpg", "./image/NZXT H7 Flow.jpg"},
						{"./image/Galaxy M31 Tempered Glass Cover.jpg", "./image/ESR Tempered Glass Protector.jpg", "./image/Skech Matrix SE Case + Glass Screen Protector.jpg"},
						{"./image/Anker 737 Power Bank.jpg", "./image/xiaomi mi power bank.jpg", "./image/Joyroom JR-L006.jpg"},
						{"./image/DigitalX X-L925BT.jpg", "./image/Sony SRS-XB13.jpg", "./image/Havit SK724 USB Speaker.jpg"},
						{"./image/airpods.jpg", "./image/headset.jpg", "./image/ShopMagics Wireless Earphones.jpg"}
					};

			


String[][] text = 
	{
		{"<html><b><big>Golden Field 8701B</big></b><br><b style=\"color:blue;\">Price: 5,499 BDT</b><br>Mid Tower lack Gaming Desktop Casing, 3 Cooling Fan (Built-In), ARGB Lighting Fan </html>",
		
		"<html><b><big>XIGMATEK-Astro EN40858</big></b><br><b style=\"color:blue;\">Price: 4,499 BDT</b><br>Mid Tower Tempered Glass ATX Gaming Casing, 4 Cooling Fan (Built-In), 2.5 “(internal) 2 Metal thickness </html>",
		
		"<html><b><big>NZXT H7 Flow</big></b><br><b style=\"color:blue;\">Price: 14,499 BDT</b><br>Mid-Tower Airflow Desktop Gaming Casing, 2 Cooling Fan (Built-In), SGCC Steel and Tempered Glass </html>"},


		{"<html><b><big>Galaxy M31 Tempered Glass Cover</big></b><br><b style=\"color:blue;\">Price: 620 BDT</b><br>Anti-Scratch, Screen Protector, Anti-oil，waterproof，HD</html>",
		
		"<html><b><big>ESR Tempered Glass Protector</big></b><br><b style=\"color:blue;\">Price: 1,490 BDT</b><br>Screen Protector for iPhone 15 Series, Anti-oil，waterproof，HD</html>",
		
		"<html><b style=\"font-size:1.2em;\">Skech Matrix SE Case + Glass Screen Protector </b><br><b style=\"color:blue;\">Price: 1,790 BDT</b><br>Scratch resistant material,Full screen coverage, Ultra clear with zero interference,Full access to all ports and controls </html>"},
		
		
		{"<html><b style=\"font-size:1.5em;\">Anker 737 Power Bank</b><br><b style=\"color:blue;\">Price: 16,400 BDT</b><br>24,000mAh capacity, 140W max output,bi-directional charging, digital display,2 USB-C Ports (140W),1 USB-A Ports (18W)</html>",
		
		"<html><b style=\"font-size:1.5em;\">Xiaomi mi power bank</b><br><b style=\"color:blue;\">Price: 2,500 BDT</b><br>Anti-Scratch, Screen Protector, Anti-oil, waterproof，HD</html>",
		
		"<html><b style=\"font-size:1.5em;\">Joyroom JR-L006</b><br><b style=\"color:blue;\">Price: 3,200 BDT</b><br>10000mAh 3.7V (37Wh) Battery Capacity, Type-C, USB-A, Wireless Charging</html>"},


		{"<html><b style=\"font-size:1.2em;\">DigitalX X-L925BT 2.1 Multimedia Bluetooth Speaker</b><br><b style=\"color:blue;\">Price: 4,400 BDT</b><br>sleek 2.1 sound 54W RMS system with, Bluetooth, USB/SD/FM support, remote control, two 3' speakers, a 5.25' subwoofer</html>",
		
		"<html><b style=\"font-size:1.5em;\">Sony SRS-XB13</b><br><b style=\"color:blue;\">Price: 5,000 BDT</b><br>cylindrical 2.1 sound system, 46mm speaker, Bluetooth 4.2, USB Type-C interface, 16 hours battery life</html>",
		
		"<html><b style=\"font-size:1.5em;\">Havit SK724 USB Speaker</b><br><b style=\"color:blue;\">Price: 620 BDT</b><br>Lightweight, 2 colorful lighting design speaker, 4ohm impedance, 90Hz-20KHz frequency response,USB</html>"},
		
		
		{"<html><b style=\"font-size:1.7em;\">AirPodsPro Wireless Bluetooth Earbuds</b><br><b style=\"color:blue;\">Price: 9,400 BDT</b><br>high-quality, water-resistant audio device with Active Noise Cancellation, Adaptive EQ, and spatial audio, 30 hours of listening time with MagSafe</html>",

		"<html><b><big>JBL Live 660NC </big></b><br><b style=\"color:blue;\">Price: 12,000 BDT</b><br>Adaptive Noise Cancelling, Ambient Aware technology, and up to 50 hours of playtime with quick charging</html>",

		"<html><b><big>ShopMagics Wireless Bluetooth Earphones</big></b><br><b style=\"color:blue;\">Price: 1050 BDT</b><br>Bluetooth, high fidelity sound, are sweat proof, have hands-free calling</html>"}
		
	};

    for (int j = 0; j < 3; j++) {
        JPanel newPanel = new JPanel();
        newPanel.setBounds(20 + j * 290, 50, 280, 500); // Set position and size
        newPanel.setBackground(Color.WHITE); // Set background color to white
        newPanel.setLayout(null); // Set layout to null for absolute positioning

        // Create an image label
        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(5, 5, 270, 270); // Set position and size
        imageLabel.setIcon(ImageResizer.resizeImage(imageNames[i][j], 270, 270)); // Resize the image to 270x270
        newPanel.add(imageLabel); // Add the image label to the new panel

        // Create a text box
			JLabel textLabel = new JLabel(text[i][j]);
            textLabel.setFont(new Font("Lato", Font.PLAIN, 15));
			textLabel.setHorizontalTextPosition(SwingConstants.CENTER);
			textLabel.setVerticalScrollBarPolicyTextPosition(SwingConstants.CENTER);
			textLabel.setBounds(5, 280, 270, 160); // Set position and size
			newPanel.add(textLabel); // Add the text box to the new panel

        // Create a "Cart" button
        JButton cartButton = new JButton("Cart");
        cartButton.setBounds(85, 445, 100, 30); // Set position and size
        newPanel.add(cartButton); // Add the button to the new panel

        anotherPanel.add(newPanel); // Add the new panel to the another panel
    }
    // Add the another panel to the panel
    panel.add(anotherPanel);
}

        // Create a scroll pane and add the panel to it
        JScrollPane scrollPane = new JScrollPane(panel);
       // scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBounds(50, 100, 900, 550);

        // Add the scroll pane to the frame
        add(scrollPane);

        setVisible(true);
    }

}

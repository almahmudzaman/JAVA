import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*/ import the ImageResizer class and the carousel class
import ImageResizer;
import carousel;*/

public class homepage extends JFrame implements ActionListener {
    public homepage() {
        setTitle("4matTech");
        setSize(1000, 700);
		setBackground(Color.YELLOW);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
			JTextField searchBar = new JTextField("Search in 4matTech");
			searchBar.setBounds(270,10,280,30);
			searchBar.setFont(new Font("Lato", Font.BOLD, 20));
			 add(searchBar);
			
			 JButton b1 = new JButton("Search");
			b1.setBackground(Color.BLACK);
			b1.setForeground(Color.WHITE);
			b1.setFont(new Font("Lato", Font.BOLD, 15));
			b1.setBounds(550,10,70,30);
			b1.setLayout(null);
			add(b1);
        
				JLabel phones = new JLabel("PHONES");
				phones.setBounds(155, 50, 75, 30);
				phones.setFont(new Font("Lato", Font.BOLD, 17));
				add(phones);

				String[] phoneOptions = {"iPhone", "Samsung", "Xiaomi", "One Plus"};
				JComboBox<String> phoneComboBox = new JComboBox<String>(phoneOptions);
				phoneComboBox.setName("Phone");
				phoneComboBox.setBounds(230, 50, 100, 30);
				phoneComboBox.setFont(new Font("Lato", Font.BOLD, 15));
				add(phoneComboBox);

				JLabel laptop = new JLabel("LAPTOP");
				laptop.setBounds(400, 50, 100, 30);
				laptop.setFont(new Font("Lato", Font.BOLD, 17));
				add(laptop);

				String[] laptopOptions = {"Apple", "Asus", "Hp", "MSI"};
				JComboBox<String> laptopComboBox = new JComboBox<String>(laptopOptions);
				laptopComboBox.setName("Laptop");
				laptopComboBox.setBounds(470, 50, 100, 30);
				laptopComboBox.setFont(new Font("Lato", Font.BOLD, 15));

				add(laptopComboBox);

				JLabel accessories = new JLabel("ACCESSORIES");
				accessories.setBounds(620, 50, 130, 30);
				accessories.setFont(new Font("Lato", Font.BOLD, 17));
				add(accessories);

				String[] accessoriesOptions = {"Casses", "Screen Protector", "Power Banks", "Speakers", "Headset"};
				JComboBox<String> accessoriesComboBox = new JComboBox<String>(accessoriesOptions);
				accessoriesComboBox.setName("Accessories");
				accessoriesComboBox.setBounds(750, 50, 150, 30);
				accessoriesComboBox.setFont(new Font("Lato", Font.BOLD, 15));
				add(accessoriesComboBox);

        // add the three image buttons here
        JButton button1 = new JButton();
        button1.setIcon(ImageResizer.resizeImage("laptop.jpg", 270, 180));
        button1.setText("Laptop");
        button1.setVerticalTextPosition(SwingConstants.TOP);
        button1.setHorizontalTextPosition(SwingConstants.CENTER);
        button1.setFont(button1.getFont().deriveFont(Font.BOLD));
        button1.setBounds(30, 440, 300, 200);
        button1.setBorder(null);
        button1.setContentAreaFilled(false);
        button1.addActionListener(this);

        JButton button2 = new JButton();
        button2.setIcon(ImageResizer.resizeImage("mobile.jpg", 270, 180));
        button2.setText("Mobile");
        button2.setVerticalTextPosition(SwingConstants.TOP);
        button2.setHorizontalTextPosition(SwingConstants.CENTER);
        button2.setFont(button2.getFont().deriveFont(Font.BOLD));
        button2.setBounds(350, 440, 300, 200);
        button2.setBorder(null);
        button2.setContentAreaFilled(false);
        button2.addActionListener(this);

        JButton button3 = new JButton();
        button3.setIcon(ImageResizer.resizeImage("accessories.jpeg", 270, 180));
        button3.setText("Accessories");
        button3.setVerticalTextPosition(SwingConstants.TOP);
        button3.setHorizontalTextPosition(SwingConstants.CENTER);
        button3.setFont(button3.getFont().deriveFont(Font.BOLD));
        button3.setBounds(680, 440, 300, 200);
        button3.setBorder(null);
        button3.setContentAreaFilled(false);
        button3.addActionListener(this);

        // add the buttons to the first panel
        firstPanel.add(button1);
        firstPanel.add(button2);
        firstPanel.add(button3);

        JPanel productPanel = new JPanel();
        productPanel.setBounds(100, 80, 800, 350);
        productPanel.setLayout(null);
        String[] images = {"image1.jpeg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};
        carousel carousel = new carousel(images);
        carousel.setBounds(100, 80, 800, 350);
        productPanel.add(carousel);

        add(productPanel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button1) {
            cardLayout.show(mainPanel, "Second");
        } else if (e.getSource() == button2) {
            cardLayout.show(mainPanel, "Third");
        } else if (e.getSource() == button3) {
            cardLayout.show(mainPanel, "Fourth");
        } else if (e.getSource() == backButton) {
            cardLayout.show(mainPanel, "First");
        }
    }

    public static void main(String[] args) {
        homepage homepage = new homepage();
    }
}

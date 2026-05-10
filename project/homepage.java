/*import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

import javax.swing.*;

public class homepage extends JFrame {
    public homepage() {
        setTitle("4matTech");
        setSize(1000, 700);
		setBackground(Color.YELLOW);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
        // Create a search bar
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
        
        // Create categories
        JLabel phones = new JLabel("PHONES");
        phones.setBounds(50, 50, 100, 30);
        add(phones);

        JLabel laptop = new JLabel("LAPTOP");
        laptop.setBounds(200, 50, 100, 30);
        add(laptop);

        JLabel accessories = new JLabel("ACCESSORIES");
        accessories.setBounds(350, 50, 100, 30);
        add(accessories);
		
		JPanel productPanel = new JPanel();
		productPanel.setBounds(100,100,800,350);

		carousel carousel = new carousel();
        carousel.setBounds(100, 100, 800, 350);
        productPanel.add(carousel);
		
		add(productPanel);


		 setVisible(true);
    }

    public static void main(String[] args) {
        homepage homepage = new homepage();
    }
}
*/
package project; // At the top of both files

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

import javax.swing.*;
import project.carousel; // Import the carousel class


public class homepage extends JFrame {
    public homepage() {
        setTitle("4matTech");
        setSize(1000, 700);
		setBackground(Color.YELLOW);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
        // Create a search bar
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
        
        // Create categories
        JLabel phones = new JLabel("PHONES");
        phones.setBounds(50, 50, 100, 30);
        add(phones);

        JLabel laptop = new JLabel("LAPTOP");
        laptop.setBounds(200, 50, 100, 30);
        add(laptop);

        JLabel accessories = new JLabel("ACCESSORIES");
        accessories.setBounds(350, 50, 100, 30);
        add(accessories);
		
		JPanel productPanel = new JPanel();
		productPanel.setBounds(100,100,800,350);
        productPanel.setLayout(null); // Set the layout of the productPanel to null

        // Create an instance of the carousel class with the images you want to display
        String[] images = {"image1.jpeg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};
        carousel carousel = new carousel(images);
        carousel.setBounds(100, 100, 800, 350); // Set the bounds of the carousel
        productPanel.add(carousel); // Add the carousel to the productPanel
		
		add(productPanel);


		 setVisible(true);
    }

    public static void main(String[] args) {
        homepage homepage = new homepage();
    }
}

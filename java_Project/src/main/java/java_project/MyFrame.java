
package java_project;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

import javax.swing.*;

public class MyFrame extends JFrame {
    public MyFrame() {
        setTitle("4matTech");
        setSize(1000, 700);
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

        // Create an empty rectangular section
        JPanel productsPanel = new JPanel();
        productsPanel.setBounds(100, 100, 800, 350);

        // Add a carousel to the rectangular section
        MyCarousel carousel = new MyCarousel();
        carousel.setBounds(100, 100, 800, 350);
        productsPanel.add(carousel);

        add(productsPanel);

        // Add arrows to the empty rectangular section
       /* ImageIcon leftArrowIcon = new ImageIcon("left_arrow.png");
        ImageIcon rightArrowIcon = new ImageIcon("right_arrow.png");
        JButton leftArrow = new JButton(leftArrowIcon);
        leftArrow.setBounds(50, 200, 50, 50);
        productsPanel.add(leftArrow);

        JButton rightArrow = new JButton(rightArrowIcon);
        rightArrow.setBounds(900, 200, 50, 50);
        productsPanel.add(rightArrow);*/

        setVisible(true);
    }

    public static void main(String[] args) {
        MyFrame myFrame = new MyFrame();
    }
}
/*
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;

public class MyFrame extends JFrame {
    public MyFrame() {
        setTitle("4matTech");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); // use BorderLayout for the frame

        // Create a search bar
    /*    JTextField searchBar = new JTextField("Search in 4matTech");
        searchBar.setFont(new Font("Lato", Font.BOLD, 20));
        add(searchBar, BorderLayout.NORTH); // add the search bar to the north region of the frame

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
        add(b1);;

        JLabel phones = new JLabel("PHONES");
        categoriesPanel.add(phones); // add the label to the panel

        JLabel laptop = new JLabel("LAPTOP");
        categoriesPanel.add(laptop); // add the label to the panel

        JLabel accessories = new JLabel("ACCESSORIES");
        categoriesPanel.add(accessories); // add the label to the panel

        add(categoriesPanel, BorderLayout.SOUTH); // add the panel to the south region of the frame

        // Create an empty rectangular section
        JPanel productsPanel = new JPanel(); // create a panel for the products
        productsPanel.setLayout(new GridLayout(2, 2, 10, 10)); // use GridLayout for the panel with 2 rows, 2 columns, and 10 pixels of horizontal and vertical gap
        productsPanel.setBackground(Color.WHITE);

        // Add a carousel to the rectangular section
        MyCarousel carousel = new MyCarousel();
        productsPanel.add(carousel); // add the carousel to the panel

        add(productsPanel, BorderLayout.CENTER); // add the panel to the center region of the frame

        setVisible(true);
    }

    public static void main(String[] args) {
        MyFrame myFrame = new MyFrame();
    }
}
*/
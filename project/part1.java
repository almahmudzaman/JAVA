/*import javax.swing.*;
import java.awt.*;

public class part1 extends JFrame {
        part1(){
						setTitle("4matTech");

		setLayout(null);
		
		JTextField tf1 = new JTextField();
        tf1.setBounds(420,40,130,30);
        tf1.setFont(new Font("Arial", Font.BOLD, 14));
        add(tf1);
		
		JButton b1 = new JButton("search here");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.RED);
		b1.setFont(new Font("Arial", Font.BOLD, 10));
        b1.setBounds(550,40,70,30);
		b1.setLayout(null);
		add(b1);
		
		setSize(1000, 700);
                setVisible(true);
        }
        public static void main(String[] args){
        new part1();
    }
}
*/

import javax.swing.*;
import java.awt.*;
import project.*;

public class part1 extends JFrame {
    part1(){
        setTitle("4matTech");
        setLayout(null);

        JTextField tf1 = new JTextField();
        tf1.setBounds(420,40,130,30);
        tf1.setFont(new Font("Arial", Font.BOLD, 14));
        add(tf1);

        JButton b1 = new JButton("search here");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.RED);
        b1.setFont(new Font("Arial", Font.BOLD, 10));
        b1.setBounds(550,40,70,30);
        b1.setLayout(null);
        add(b1);

        // Create the second frame
        JFrame frame2 = new JFrame("SecondFrame");
        frame2.setLayout(new GridLayout(2, 1));
        frame2.setSize(500, 350); // Set the size of the second frame
        frame2.setVisible(true); // Make the second frame visible

        // Create the SecondFrame object
        SecondFrame SecondFrame = new SecondFrame(" ");

        // Add the SecondFrame to the second frame
        frame2.add(SecondFrame);

        // Set the location of the second frame relative to the main frame
        frame2.setLocationRelativeTo(this);

        // Prevent the user from resizing the frames
        this.setResizable(false);
        frame2.setResizable(false);

        setSize(1000, 700);
        setVisible(true);
    }
    public static void main(String[] args){
        new part1();
    }
}

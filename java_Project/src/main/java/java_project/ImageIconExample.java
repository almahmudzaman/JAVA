
package java_project;


    import javax.swing.*;

public class ImageIconExample extends JFrame {

  public ImageIconExample() {
    // Create an ImageIcon from a file
    ImageIcon icon = new ImageIcon("product1.png");

    // Create a JLabel and set the icon
    JLabel label = new JLabel();
    label.setIcon(icon);

    // Add the label to the frame
    add(label);

    // Set the frame properties
    setTitle("ImageIcon Example");
    setSize(300, 200);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
  }

  public static void main(String[] args) {
    // Create and show the frame
    ImageIconExample frame = new ImageIconExample();
    frame.setVisible(true);
  }
}



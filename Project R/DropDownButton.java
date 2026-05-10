// Import the swing package for GUI components
import javax.swing.*;

// Create a class that extends JFrame
public class DropDownButton extends JFrame {

    // Create a constructor
    public DropDownButton() {
        super("Drop-Down Button Example");

        JPanel panel = new JPanel();
        String[] phoneOptions = {"Phone","iPhone", "Samsung", "Xiaomi", "One Plus"};
        JComboBox<String>  = new JComboBox<String>(phoneOptions);
		phoneComboBox.setBounds (50, 80, 200, 50);
     //   phoneComboBox.setName("Phone");
        panel.add(phoneComboBox);
        add(panel);

        // Set the size and location of the frame
        setSize(300, 100);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    public static void main(String[] args) {
        DropDownButton dropDownButton = new DropDownButton();
    }
}

import javax.swing.*;
import java.awt.event.*;

public class ButtonExample {
  public static void main (String [] args) {
    JFrame frame = new JFrame ("Button and Drop-Down List Example");
    frame.setSize (300, 300);
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo (null);

    JPanel panel = new JPanel ();
    panel.setLayout (null);
    frame.add (panel);

    JButton button = new JButton ("Phone");
    button.setBounds (50, 50, 200, 30);
    panel.add (button);*/

	String [] companies = { "Phone","iPhone", "Samsung", "Xiaomi", "One Plus" };
    JComboBox<String> list = new JComboBox<String> (companies);
    list.setBounds (50, 80, 200, 30);
    panel.add (list);

    button.addActionListener (new ActionListener () {
      public void actionPerformed (ActionEvent e) {
        list.showPopup ();
      }
    });*/

    frame.setVisible (true);
  }
}

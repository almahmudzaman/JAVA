import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchBoxExample extends JFrame {

    private JTextField textField; // the text field for entering the search query
    private JButton button; // the button for triggering the search action
    private JLabel label; // the label for showing the search results

    public SearchBoxExample() {
        // set the title, size, location, and default close operation of the frame
        setTitle("Search Box Example");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // create a panel and set its layout to BorderLayout
        JPanel panel = new JPanel(new BorderLayout());

        // create a text field and set its preferred size
        textField = new JTextField();
        textField.setPreferredSize(new Dimension(300, 20));

        // create a button and set its text to "Search"
        button = new JButton("Search");

        // create a label and set its text to "No results"
        label = new JLabel("No results");

        // add an action listener to the button to perform the search action when the button is clicked
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // get the user input from the text field
                String input = textField.getText();

                // perform the search logic here
                // for example, you can use a database connection, a web service, a file reader, etc.
                // to get the data that matches the input
                // for simplicity, we will just use a dummy data source
                String[] data = {"apple", "banana", "carrot", "date", "eggplant"};

                // initialize a variable to store the search result
                String result = "";

                // loop through the data and check if any element contains the input
                for (String element : data) {
                    if (element.contains(input)) {
                        // if yes, append the element to the result
                        result += element + " ";
                    }
                }

                // if the result is not empty, set the label text to the result
                if (!result.isEmpty()) {
                    label.setText(result);
                } else {
                    // otherwise, set the label text to "No results"
                    label.setText("No results");
                }
            }
        });

        // add the text field, the button, and the label to the panel
        panel.add(textField, BorderLayout.WEST);
        panel.add(button, BorderLayout.EAST);
        panel.add(label, BorderLayout.SOUTH);

        // add the panel to the frame
        add(panel);

        // make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        // create an instance of the SearchBoxExample class
        new SearchBoxExample();
    }
}

import javax.swing.*;
import java.awt.*;

public class MainFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Website");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);

        // create an object of the second file's class
        SecondFrame secondFrame = new SecondFrame("Carousel");

        // create a panel with some components
        

        // create a split pane with the second frame and the panel
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, secondFrame, panel);
		splitPane.setBounds(50,40,900,350);
        //splitPane.setDividerLocation(200);
        //splitPane.setDividerSize(10);

        // add the split pane to the frame's content pane
        frame.getContentPane().add(splitPane);
        frame.setVisible(true);
    }
}

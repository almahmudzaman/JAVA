import javax.swing.*;

public class JavaGui {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setTitle("gui");
        frame.setSize(600, 400);
        frame.setLocation(200, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JInternalFrame frame1 = new JInternalFrame("Frame 1");
        frame1.setSize(150, 200);
        frame1.setLocation(0, 0);
        frame1.setClosable(true);
        frame1.setResizable(true);
        frame1.setVisible(true);

        JInternalFrame frame2 = new JInternalFrame("Frame 2");
        frame2.setSize(300, 200);
        frame2.setLocation(300, 0);
        frame2.setClosable(true);
        frame2.setResizable(true);
        frame2.setVisible(true);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, frame1, frame2);
        splitPane.setDividerLocation(300);
        splitPane.setDividerSize(10);

        frame.getContentPane().add(splitPane);
        frame.setVisible(true);
    }
}

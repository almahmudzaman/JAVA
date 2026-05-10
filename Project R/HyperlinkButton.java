import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;
import javax.swing.JButton;
import javax.swing.JFrame;

public class HyperlinkButton {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Hyperlink Button");
        JButton button = new JButton("Open Bing");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Desktop.getDesktop().browse(new URI("https://www.bing.com"));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        frame.getContentPane().add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

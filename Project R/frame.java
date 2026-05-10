import javax.swing.*;
public class frame extends JFrame {
  public frame() {
    setTitle("This is a frame");
    JButton button = new JButton("Click me");
    add(button);
    setSize(400, 300);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(null);
    setVisible(true);
  }
  public static void main(String[] args) {
    new frame();
  }
}

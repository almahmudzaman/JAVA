import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class carousol extends JPanel implements ActionListener {
    private int currentIndex = 0;
    private final JLabel[] products;
    private final Timer timer;
    private final CardLayout cardLayout;

    public carousol() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);
        setBackground(Color.WHITE);

        products = new JLabel[5];

        for (int i = 0; i < products.length; i++) {
          products[i] = new JLabel(new ImageIcon("product" + (i + 1) + ".jpg"));
          products[i].setHorizontalAlignment(SwingConstants.CENTER);
          products[i].setVerticalAlignment(SwingConstants.CENTER);
          products[i].setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
          add(products[i], String.valueOf(i));
        }

        cardLayout.show(this, String.valueOf(currentIndex));

        timer = new Timer(3000, this);
        timer.setInitialDelay(0);
        timer.setRepeats(true);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        currentIndex = (currentIndex + 1) % products.length;
        cardLayout.show(this, String.valueOf(currentIndex));
    }
}

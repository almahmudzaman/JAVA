package atm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SecondFrame extends JInternalFrame {
    private JPanel panel;
    private final JScrollPane scrollPane;
    private int currentIndex = 0;

    public SecondFrame(String title) {
        super(title);
        setSize(900, 350);
        setLocation(0, 0);
        setClosable(true);
        setResizable(true);
        setVisible(true);

        // add the carousel of panels to the internal frame
        panel = new JPanel(new GridLayout(1, 0));
        for (int i = 0; i < 10; i++) {
            JPanel contentPanel = new JPanel();
            contentPanel.setPreferredSize(new Dimension(900, 350));
            contentPanel.add(new JLabel("Page " + (i + 1)));
            panel.add(contentPanel);
        }

        scrollPane = new JScrollPane(panel);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        JButton prevButton = new JButton("<");
        prevButton.addActionListener((ActionEvent e) -> {
            currentIndex--;
            if (currentIndex < 0) {
                currentIndex = panel.getComponentCount() - 1;
            }
            Component component = panel.getComponent(currentIndex);
            Rectangle bounds = new Rectangle(component.getX(), component.getY(), 1, 1);
            panel.scrollRectToVisible(bounds);
        });

        JButton nextButton = new JButton(">");
        nextButton.addActionListener((ActionEvent e) -> {
            currentIndex++;
            if (currentIndex >= panel.getComponentCount()) {
                currentIndex = 0;
            }
            Component component = panel.getComponent(currentIndex);
            Rectangle bounds = new Rectangle(component.getX(), component.getY(), 1, 1);
            panel.scrollRectToVisible(bounds);
        });

        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(prevButton, BorderLayout.WEST);
        buttonPanel.add(nextButton, BorderLayout.EAST);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}

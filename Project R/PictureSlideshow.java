import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class PictureSlideshow extends JPanel implements ActionListener {

    private BufferedImage[] images; // array of images to display
    private int index; // current index of the image array
    private Timer timer; // timer to change the image
    private final int DELAY = 3000; // delay in milliseconds

    public PictureSlideshow(String[] filenames) {
        // load the images from the given filenames
        images = new BufferedImage[filenames.length];
        for (int i = 0; i < filenames.length; i++) {
            try {
                images[i] = ImageIO.read(new File(filenames[i]));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        // set the initial index to 0
        index = 0;
        // create and start the timer
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // draw the current image
        g.drawImage(images[index], 0, 0, this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // update the index to the next image
        index = (index + 1) % images.length;
        // repaint the panel
        repaint();
    }

    public static void main(String[] args) {
        // create a frame to display the panel
        JFrame frame = new JFrame("Picture Slideshow");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        // create a panel with the given image filenames
        PictureSlideshow panel = new PictureSlideshow(args);
        frame.add(panel);
        frame.setVisible(true);
    }
}

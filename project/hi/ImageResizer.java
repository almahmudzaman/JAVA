import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;

// Create a class for resizing images
public class ImageResizer {

    // Define a static method that takes an image file name, a target width, and a target height as parameters
    // and returns a scaled image icon
    public static ImageIcon resizeImage(String fileName, int targetWidth, int targetHeight) {
        try {
            // Read the image from the file
            Image image = ImageIO.read(new File(fileName));
            // Resize the image to the target width and height
            Image scaledImage = image.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            // Create and return an image icon from the scaled image
            return new ImageIcon(scaledImage);
        } catch (Exception e) {
            // Handle the exception
            e.printStackTrace();
            // Return null if the image cannot be resized
            return null;
        }
    }
}

/*
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;

public class ImageResizer {

    public static BufferedImage resizeImage(String fileName, int targetWidth, int targetHeight) throws IOException {
        // Read the image from the file
        BufferedImage originalImage = ImageIO.read(new File(fileName));

        // Create a new BufferedImage object with the desired dimensions
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, originalImage.getType());

        // Get the Graphics2D object of the resized image
        Graphics2D graphics2D = resizedImage.createGraphics();

        // Set the rendering hints to achieve high-quality resizing
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw the original image onto the resized image
        graphics2D.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);

        // Dispose of the Graphics2D object
        graphics2D.dispose();

        // Return the resized image
        return resizedImage;
    }
}
*/
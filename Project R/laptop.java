import javax.swing.*;
import java.awt.*;

public class laptop 
{
	public static void main(String[] arg)
	{
		JFrame laptop = new JFrame();
		laptop.setSize(300, 200);
        laptop.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		ImageIcon icon = new ImageIcon("laptop.jpg");

		Image image = icon.getImage();

		Image resizedImage = image.getScaledInstance(
			laptop.getWidth(), 
			laptop.getHeight(), 
			Image.SCALE_SMOOTH 
		);

		JLabel l1 = new JLabel(new ImageIcon(resizedImage));

		
		laptop.add(l1); 
		laptop.setVisible(true);	
	}
}

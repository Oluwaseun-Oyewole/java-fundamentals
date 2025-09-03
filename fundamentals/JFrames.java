package fundamentals;
import java.awt.Color;
import javax.swing.JFrame;

public class JFrames {
	public static void main(String[] args) {
	JFrame jframe = new JFrame();
	jframe.setVisible(true); //make frame visible
	jframe.setSize(420, 420);
	jframe.setTitle("JFrame title");
	jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of the application
	jframe.setResizable(false); //prevent from being resize
	
	
	jframe.getContentPane().setBackground(new Color(0,255,240));
	}
}
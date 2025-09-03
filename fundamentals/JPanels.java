package fundamentals;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class JPanels {
	public static void main(String[] args) {
	JPanel redPanel = new JPanel();
	JPanel bluePanel = new JPanel();
	JPanel greenPanel = new JPanel();
	JFrame frame = new JFrame();
	JLabel label = new JLabel();
	
	
//	label
	label.setText("Hello world");
	label.setForeground(Color.white); 
	label.setVerticalAlignment(label.TOP);
	label.setBounds(0, 0, 75, 75);
	
//	panel
	redPanel.setBackground(Color.RED);
	redPanel.setBounds(0, 0, 250, 250);
	
	bluePanel.setBackground(Color.BLUE);
	bluePanel.setBounds(250, 0, 250, 250);
	
	
	greenPanel.setBackground(Color.GREEN);
	greenPanel.setBounds(0, 0, 500, 500);
//	greenPanel.setLayout(new BorderLayout());
	

	frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
//	frame.setLayout(null);
	frame.setSize(700, 700);
	frame.setVisible(true);
	frame.add(redPanel);
	frame.add(bluePanel);
	frame.add(greenPanel);
	greenPanel.add(label);
	}
} 
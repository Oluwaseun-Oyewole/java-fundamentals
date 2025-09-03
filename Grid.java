import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;


public class Grid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame();
//		JPanel panel = new JPanel();
		
//		panel.setPreferredSize(new Dimension(250, 250 ));
//		panel.setBackground(Color.LIGHT_GRAY);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		frame.setLayout(new GridLayout(3, 3, 5, 5));
		frame.setSize(500, 500); 
		
	
		frame.add(new JButton("1"));
		frame.add(new JButton("2"));
		frame.add(new JButton("3"));
		frame.add(new JButton("4"));
		frame.add(new JButton("5"));
		frame.add(new JButton("6"));
		frame.add(new JButton("7"));
		frame.add(new JButton("8"));
		frame.add(new JButton("9"));
		frame.add(new JButton("10"));
		
	}

}

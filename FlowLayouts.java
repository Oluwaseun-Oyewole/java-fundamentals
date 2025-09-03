import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class FlowLayouts {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame();
		JPanel panel = new JPanel();
		
		panel.setPreferredSize(new Dimension(250, 250 ));
		panel.setBackground(Color.LIGHT_GRAY);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
		frame.setSize(500, 500); 
		
		JButton button = new JButton();
		panel.add(new JButton("1"));
		panel.add(new JButton("2"));
		panel.add(new JButton("3"));
		panel.add(new JButton("4"));
		panel.add(new JButton("5"));
		panel.add(new JButton("6"));
		panel.add(new JButton("7"));
		panel.add(new JButton("8"));
		panel.add(new JButton("9"));
		panel.add(new JButton("10"));
		
		frame.add(panel);
//		JPanel panel1 = new JPanel();
//		JPanel panel2 = new JPanel();
//		JPanel panel3 = new JPanel();
//		JPanel panel4 = new JPanel();
//		JPanel panel5 = new JPanel();
//		
//		//		colors
//		panel1.setBackground(Color.BLUE);
//		panel2.setBackground(Color.RED);
//		panel3.setBackground(Color.GREEN);
//		panel4.setBackground(Color.YELLOW);
//		panel5.setBackground(Color.GRAY); 
//		
//		
//		panel1.setPreferredSize(new Dimension(100, 100));
//		panel2.setPreferredSize(new Dimension(100, 100));
//		panel3.setPreferredSize(new Dimension(100, 100));
//		panel4.setPreferredSize(new Dimension(100, 100));
//		panel5.setPreferredSize(new Dimension(100, 100));
		
//		frame.setLayout(new BorderLayout(10, 10));
//		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOS E);
//		frame.setVisible(true);
//		frame.setSize(500, 500); 
//		frame.add(panel5, BorderLayout.CENTER );
//		frame.add(panel4, BorderLayout.SOUTH);
//		frame.add(panel3, BorderLayout.EAST);
//		frame.add(panel1, BorderLayout.NORTH);
//		frame.add(panel2, BorderLayout.WEST);
		
		

	}

}

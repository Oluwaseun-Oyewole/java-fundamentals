package fundamentals;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;


// labels functions as a display area in a JFrame

public class Labels {	public static void main(String[] args) {
	JFrame jframe = new JFrame();
	Border border = BorderFactory.createLineBorder(Color.GREEN);
	
	JLabel label = new JLabel();
	label.setText("This will create a label");
	label.setHorizontalTextPosition(label.CENTER);
	label.setVerticalTextPosition(label.CENTER);
	label.setForeground(Color.red);
    label.setFont(new  Font("MV Boli", Font.BOLD, 10));
	label.setBorder(border);
	label.setOpaque(true);
	label.setIconTextGap(-25);
	label.setVerticalAlignment(JLabel.CENTER); //set vertical position of icon+text within the label
	label.setHorizontalAlignment(JLabel.CENTER);
	
	
	jframe.add(label);
	jframe.setVisible(true);
	jframe.setSize(420, 420);
	jframe.setLayout(null);
	jframe.setTitle("JFrame title");
	jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	jframe.setResizable(false);
	jframe.pack();
	
	
	jframe.getContentPane().setBackground(new Color(0,255,240));
	}
}
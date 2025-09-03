import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
//import javax.swing.JPanel;
//import javax.swing.JLabel;


class MyFrame extends JFrame implements ActionListener {
	JButton button;
	MyFrame(){
		JButton button = new JButton();
		button.setBounds(200, 100, 200, 50);
		button.setText("Click me");
		button.addActionListener((a) -> System.out.println("Button clicked"));
		button.setFocusable(false);
		button.setHorizontalTextPosition(button.CENTER);
		button.setVerticalTextPosition(button.CENTER);
		button.setFont(new  Font("Comic sans", Font.BOLD, 30));
		button.setForeground(Color.cyan);
		button.setBackground(Color.LIGHT_GRAY);
//		button.addActionListener(this);
		
		this.setLayout(null);
		this.setVisible(true);
		this.setTitle("Java");
		this.setSize(500, 500);
		this.setDefaultCloseOperation(this.EXIT_ON_CLOSE);
		
		this.add(button);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == button) {
			System.out.println("Button is clicked again");
		}
		// TODO Auto-generated method stub
		
	}
}

public class Button {
	public static void main(String[] args) {
		MyFrame frame = new MyFrame();
 
	}
} 
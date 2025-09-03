package fundamentals;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;


public class AudioPlayer {
	public static void main(String[] args) throws UnsupportedAudioFileException, LineUnavailableException {
		try {
			try (Scanner scanner = new Scanner(System.in)) {
                File file = new File("gray.wav");
                AudioInputStream audioStream= AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream); 
                
                String response = "";                             
                while(!response.equals("Q")) {
                	System.out.println("P = play, R = reset, Q = quit, S = stop");
                	System.out.println("Enter your choice");
                				
                	response = scanner.next();
                	response = response.toUpperCase();
                					
                	switch(response) {
                	case "P" -> clip.start();
                		
                	case "S" -> clip.stop();
                		
                	case "Q" -> clip.close();
                	
                	case "R" -> clip.setMicrosecondPosition(0);
                	
                	default -> System.out.println("Not a valid m ethod");
                	}
                }
            }
			
		}
		catch(IOException  e){
			e.printStackTrace();
		} 
		
	
	}
}
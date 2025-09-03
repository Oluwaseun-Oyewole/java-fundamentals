package fundamentals;
public class Swap {
    	public static void main(String[] args) {           
            String x = "water";
            String y = "Kool Aid"; 
            
            String temp;
            temp = x;
            x=y;
            y=temp;
            
            System.out.print(x+"\n");
            System.out.print(y);
        }
}

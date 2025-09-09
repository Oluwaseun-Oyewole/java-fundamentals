package DSA;
import java.util.Stack;

public class JavaStack {

    // Stack is a LIFO data structure

    // stack use cases
    // undo/redo features in text editors
    // backward/forward through browser history
    // backtracking algorithms (maze navigation, search through file directories)
    // calling function (call stack)


    public  static void main(){
        Stack<String> stack = new Stack<String>();
        stack.push("MineCraft");
        stack.push("Sky room");
        stack.push("Doom");


        for(int i=0; i<stack.size(); i++){
            System.out.println(stack);

        }
        String popped = stack.pop();
        System.out.println("Popped is "+popped);
        // System.out.println(stack.empty());
        System.out.println(stack.peek());
    }
    
}

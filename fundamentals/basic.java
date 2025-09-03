
package fundamentals;
class  A {
    public void show(){
        System.out.println("In A show");
    }
}

// class  B extends  A {
//     public void show(){
//         System.out.println("In B show");
//     }
// }

public class basic  {
    public static void main(String[] args) {
        // inner anonymous class
        A obj = new A()
        {
            public  void show() {
                System.out.println("In B show");
            }
        };

        obj.show();
 
    }
    
}

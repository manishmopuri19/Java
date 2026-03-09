//area of a circle,rectangle,triangle based on the input.
import java.util.Scanner;
public class Shapes{
   public interface Circle {
        void drawCircle();
    }
    public interface Rectangle {
        void drawRectangle();
    }
    public interface Triangle {
        void drawTriangle();
    }
}


class Exam1 {

    Shapes.Circle s=new Shapes.Circle(){
        @Override
        public void drawCircle(){
            System.out.println("kcn");
        }
    };
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no.of the shapes");
        int n=sc.nextInt();
    }
}
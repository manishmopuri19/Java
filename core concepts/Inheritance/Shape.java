public interface Shape {
   public double area();
   public void perimiter();
}

class Circle implements Shape{
    private int r;

    public int getr(){
        return r;
    }
   Circle(int r){
    this.r=r;
   }
    @Override
    public double area(){
        double area=3.14*r*r;
        return area;
    }

    @Override
   public void perimiter(){
    double perim=2*r*3.14;
     System.out.println("The permiter of a circle is : "+perim);
   }

} 
class Rectangle implements Shape{

    int length;
    int breath;
    Rectangle(int length,int breath){
        this.length=length;
        this.breath=breath;
    }
    @Override
    public double area(){
double area=length*breath;

return area;

    }

    @Override
   public void perimiter(){
    int permi=2*(length+breath);
     System.out.println("The permiter of a circle is : "+permi);
   }
}

class Measurements{
    public static void main(String[] args) {
        Circle c=new Circle(3);
        Rectangle r=new Rectangle(10, 20);
        double result_circle=c.area();
        System.out.println("The area of a circle is : "+result_circle);
        c.perimiter();
        System.out.println("========================================================");
        double result_recta=r.area();
        System.out.println("The are of the rectangle is : "+result_recta);
        r.perimiter();
    }
}
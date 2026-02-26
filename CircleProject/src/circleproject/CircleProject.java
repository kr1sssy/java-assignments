
package circleproject;

class Circle2D{
    private double x;
    private double y;
    private double radius;
    
    
    public Circle2D(){
        this(0, 0, 1);
    }
    
    public Circle2D(double newX, double newY, double newRadius){
        x = newX;
        y = newY;
        radius = newRadius;
    }
    
    public double getX(){
        return x;
    }
    
    public double getY(){
        return y;
    }
    
    public double getRadius(){
        return radius;
    }
    
    public double getArea(){
        return Math.PI * radius * radius;
    }
    
    public double getCircumference(){
        return 2 * Math.PI * radius;
    }
    
    public boolean contains(double newX, double newY){
        // Calculate distance form circle center to a point
        return Math.sqrt(
                Math.pow((x-newX), 2) + 
                Math.pow((y - newY), 2)) <= radius;
    }
    
    public boolean contains(Circle2D newCircle){
        return Math.sqrt(
                Math.pow((x-newCircle.getX()), 2) + 
                Math.pow((y - newCircle.getY()), 2)) + 
                newCircle.getRadius() <= radius;
    }
    
    public boolean overlaps(Circle2D newCircle){
                return Math.sqrt(
                Math.pow((x-newCircle.getX()), 2) + 
                Math.pow((y - newCircle.getY()), 2)) < newCircle.getRadius() + radius;
    }
    
}

public class CircleProject {

    public static void main(String[] args) {
        // Create circle1 with x=2 y=2 and radius 5.5
        Circle2D circle1 = new Circle2D(2, 2, 5.5);
        System.out.println("The area of circle1 is: " + circle1.getArea());
        System.out.println("The circumference of circle1 is: " + circle1.getCircumference());
        System.out.println("Test1: " + circle1.contains(3, 3));
        System.out.println("Test2: " + circle1.contains(new Circle2D(4, 5, 10.5)));
        System.out.println("Test3: " + circle1.overlaps(new Circle2D(3, 5, 2.3)));

    }
    
}

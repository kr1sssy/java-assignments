
package triangleheritance;
import java.util.*;

class GeometricObject{
    protected String color = "white";
    protected boolean filled;
    protected java.util.Date dateCreated;
    
    // Default geometric object
    public GeometricObject(){
        dateCreated = new java.util.Date();
    }
    
    // Construct a geometric object with specified color and filled value
    public GeometricObject(String color, boolean filled){
        dateCreated = new java.util.Date();
        this.color = color;
        this.filled = filled;
    }
    
    //Return a color 
    public String getColor(){
        return color;
    }
    
    // Set new color
    public void setColor(String color){
        this.color = color;
    }
    
    //Return filled 
    public boolean isFilled(){
        return filled;
    }
    
    // Set a new filled
    public void setFilled(boolean filled){
        this.filled = filled;
    }
    
    // Get the date
    public String toString(){
        return "created on " + dateCreated + "\ncolor" + color +
                " and filled: " + filled;
    }   
}

class Triangle extends GeometricObject{
    private double side1 = 1.0;
    private double side2 = 1.0;
    private double side3 = 1.0;

    public Triangle(){
    }
    
    public Triangle(double side1, double side2, double side3){
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    public double getSide1(){
        return side1;
    }
    
    public double getSide2(){
        return side2;
    }
    
    public double getSide3(){
        return side3;
    }
    
    public double getArea(){
        double s =(side1 + side2 + side3)/2;
        double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        return area;
    }
    
    public double getPerimeter(){
        return side1 + side2 + side3;
    }
    
    @Override
    public String toString() {
        return "Triangle: side1 = " + side1 + " side2 = " + side2 + " side3 = " + side3;
    }
    
}

public class TriangleHeritance {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the three lengths of the sides of the triangle:");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        input.nextLine();
        System.out.println("What color is your triangle?");
        String color = input.nextLine();

        System.out.println("Please enter 1 if your triangle is filled or 0 if it is not filled:");
        String filledInput = input.next();
        boolean filled;
        if ("1".equals(filledInput) || "true".equalsIgnoreCase(filledInput)) {
            filled = true;
        } else if ("0".equals(filledInput) || "false".equalsIgnoreCase(filledInput)) {
            filled = false;
        } else {
            System.out.println("Invalid value for filled. Defaulting to false.");
            filled = false;
        }

        Triangle triangle = new Triangle(side1, side2, side3);
        triangle.setColor(color);
        triangle.setFilled(filled);

        System.out.println();
        System.out.println(triangle.toString());
        System.out.println("The area of your triangle is: " + triangle.getArea());
        System.out.println("The perimeter of your triangle is " + triangle.getPerimeter());
        System.out.println("The color of your triangle is: " + triangle.getColor());
        System.out.println("Is your triangle filled? " + triangle.isFilled());
    }
    
}

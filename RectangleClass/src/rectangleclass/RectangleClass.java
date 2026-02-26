
package rectangleclass;

public class RectangleClass {

    public static void main(String[] args) {
        // Create a rectangle with width 4 ang height 10
        Rectangle rectangle1 = new Rectangle(4, 40);
        System.out.println("The area of the rectangle with the width of " + rectangle1.width + " and the height of " + 
                rectangle1.height + " is " + rectangle1.getArea());
        System.out.println("The perimeter for the same rectangle is " + rectangle1.getPerimeter());
        System.out.println("The height of the rectangle is " + rectangle1.getHeight());
        System.out.println("The width of the rectangle is " + rectangle1.getWidth());
        
        // Create a rectangle with width of 3.5 and height of 35.9
        Rectangle rectangle2 = new Rectangle(3.5, 35.9);
        System.out.println("The area of the rectangle with the width of " + rectangle2.width + " and the height of " + 
                rectangle2.height + " is " + rectangle2.getArea());
        System.out.println("The perimeter for the same rectangle is " + rectangle2.getPerimeter());
                System.out.println("The height of the rectangle is " + rectangle2.getHeight());
        System.out.println("The width of the rectangle is " + rectangle2.getWidth());
    }
    
}

class Rectangle{
    double width;
    double height;
    
    // Construct a rectangle with rdius 1
    Rectangle(){
        width = 1; 
        height = 1;
    }
    
    // Construct a rectangle with specific measurments
    Rectangle(double newWidth, double newHeight){
        width = newWidth;
        height = newHeight;      
    }
    
    // Return area of this rectangle
    double getArea(){
        return width*height;
    }
    
    // Return perimeter of the rectangle 
    double getPerimeter(){
        return 2*(width+height);
    }
    
    // Return the width of the rectangle
    double getWidth(){
        return width;
    }
    
    // Return the the height of the rectagle
    double getHeight(){
        return height;
    }
}
    


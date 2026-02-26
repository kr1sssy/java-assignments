
package staticcircle;



    class CircleWithStaticMembers{
        /** The radius of the circle*/
        double radius;
        //The number of the objects created
        static int numberOfObjects = 0;
        
        /** Construct a circle w radius 1*/
        CircleWithStaticMembers(){
            radius = 1.0;
            numberOfObjects++;
        }
        //Construct a circle with specified radius
        CircleWithStaticMembers(double newRadius){
            radius = newRadius;
            numberOfObjects++;
        }
        //Return number of objects
        static int getNumberOfObjects(){
            return numberOfObjects;
        }
        // Return area of this circle
        double getArea(){
           return radius*radius*Math.PI;
        }
    }
    public class StaticCircle {
    public static void main(String[] args) {
        System.out.println("Before creating objects");
        System.out.println("The number of Circle objects is " + CircleWithStaticMembers.numberOfObjects);
        
        //Create c1
        CircleWithStaticMembers c1 = new CircleWithStaticMembers();
        
        // Display c1 before c2 is created
        System.out.println("\nAfter creating c1");
        System.out.println("c1: radius (" +c1.radius + ") and number of Circle objects (" + c1.numberOfObjects + ")");
        
        //Create c2
        CircleWithStaticMembers c2 = new CircleWithStaticMembers(5);
        
        //Modify c1
        c1.radius = 9;
        //display c1 and c2 after c2 was created
        System.out.println("\nAfter creating c2 and modifying c1");
        System.out.println("C1: raadius(" + c1.radius + ") and number of Circle onjects (" + c1.numberOfObjects + ")");
        System.out.println("c2 : radius (" + c2.radius + ") and number of Circle objects (" + c2.numberOfObjects + ")");
    }
    
}

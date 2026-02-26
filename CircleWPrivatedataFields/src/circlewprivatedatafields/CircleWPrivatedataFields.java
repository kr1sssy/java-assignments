
package circlewprivatedatafields;

public class CircleWPrivatedataFields {

    public static void main(String[] args) {
        //Ctreate a circle with radius 5.0
        CirclePrivate myCircle = new CirclePrivate(5.0);
        System.out.println("The area of the circle of radius " + myCircle.getRadius() + " is "  + myCircle.getArea());
        
        // Increase myCircles's radius by 10%
        myCircle.setRadius(myCircle.getRadius()* 1.1);
        System.out.println("The area of the circle of radius " +myCircle.getRadius() + " is " + myCircle.getArea());
        
        System.out.println("The number of objects created is " + CirclePrivate.getNumberOfObjects());
    }
    
}

    class CirclePrivate{
        private double radius = 1;
        private static int numberOfObjects = 0;
        
        public CirclePrivate(){
        numberOfObjects++;
        }
        
        //COnstructor with specified radius
        public CirclePrivate(double newRadius){
            radius = newRadius;
            numberOfObjects++;
        }
        //Return radius
        public double getRadius(){
            return radius;
        }
        // Set new radus
        public void setRadius(double  newRadius){
            radius = (newRadius >= 0)? newRadius : 0;
        }
        
        //retur number of objects
        public static int getNumberOfObjects(){
            return numberOfObjects;
        }
        
        // Return area of this circle
        public double getArea(){
            return radius * radius * Math.PI;
        }

    }    


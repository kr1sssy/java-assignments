
package pointcoordinate;
import java.util.*;

public class PointCoordinate {

    public static void main(String[] args) {
        // Create scanner
        Scanner input = new Scanner(System.in);
        
        MyPoint p0 = new MyPoint();
        
        MyPoint p1 = new MyPoint (10, 30.5);
        
        System.out.println("The distance between (0,0) and (10,30.5) is " + p0.getDistance(p0, p1));
        
        System.out.print("Please enter the x coordinate for your point: ");
        double x = input.nextDouble();
        
        System.out.print("Please enter the y coordinate for your point: ");
        double y = input.nextDouble();
        
        MyPoint p2 = new MyPoint(x, y);
        
        System.out.println("The distance between your point and (10,30.5) is "+ p2.getDistance(p2, p1));
    }
    
    static class MyPoint{
        private double x;
        private double y;
        
        public MyPoint(){
            this(0, 0);
        }
        
        public MyPoint(double x, double y){
            this.x = x;
            this.y = y;
        }
        
        public double getDistance(MyPoint p1, MyPoint p2) {
            double dx = p1.x - p2.x;
            double dy = p1.y - p2.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
}
}

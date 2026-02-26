
package quadraticequatiohomework;
import java.util.*;

class QuadraticEquation{
    private double a;
    private double b;
    private double c;
    
    QuadraticEquation(double newA, double newB, double newC){
    a = newA;
    b = newB;
    c = newC;
    }
    
    double getA(){
        return a;
    }
    double getB(){
       return b;
    }
    double getC(){
        return c;
    }
    
    double getDiscriminant(){
        return (Math.pow(b, 2) - 4 * a * c);
    }
    
    double getRoot1(){
        return (-b + Math.sqrt(Math.pow(b, 2) - 4 * a * c))/(2 * a);
    }
    
    double getRoot2(){
    return (-b - Math.sqrt(Math.pow(b, 2) - 4 * a * c))/(2 * a);
    }
    
}

public class QuadraticEquatioHomework {

    public static void main(String[] args) {
      Scanner input =new Scanner(System.in);
      System.out.print("Enter a, b, c: ");
      double a = input.nextDouble();
      double b = input.nextDouble();
      double c = input.nextDouble();
      
      
      QuadraticEquation equation = new QuadraticEquation(a, b, c);
      
      if(equation.getDiscriminant() == 0){
          System.out.println("The equation has one root " +  equation.getRoot1());
      } else if (equation.getDiscriminant() > 0){
          System.out.println("The equation has two roots "+ equation.getRoot1() + " and " + equation.getRoot2());
      } else {
          System.out.println("The equation has no real roots");
      }
    }
   

}

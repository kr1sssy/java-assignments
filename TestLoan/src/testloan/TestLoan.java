
package testloan;
import java.util.*;

public class TestLoan {
    public static void main(String[] args) {
      // Create a scanner
      Scanner input = new Scanner(System.in);
      
      // nter yearly interest rate
      System.out.print("Enter annual interest rate, e.g 0.25: ");
      double annualInterestRate = input.nextDouble();
      
      //Enter number of years
      System.out.print("Enter number of years as an integer: ");
      int numberOfYears = input.nextInt();
      
      // Enter loan amount 
      System.out.print("Enter loan amount, e.g., 120000.95: ");
      double loanAmount = input.nextDouble();
      
      // Create loan object
      Loan loan = new Loan(annualInterestRate, numberOfYears, loanAmount);
      
      // Display loan dat, monhtly payment, and total payment
      System.out.printf("The loan was created on %s\nThe monthly payment is %s.2f\nThe total payment is %.2f\n", loan.getLoanDate().toString(), loan.getMonthlyPayment(), loan.getTotalPayment());
    }
    
}


class Loan{
    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;
    private java.util.Date loanDate;
    
    //no-arg constructor
    public Loan(){
        this(2.5, 1, 1000);
    }
    
    // Construct a loan with specified annual interest rate, number if year, and loan amount
    public Loan(double annualInterestRate, int numberOfYears, double loanAmount){
        this.annualInterestRate = annualInterestRate;
        this.numberOfYears = numberOfYears;
        this.loanAmount = loanAmount;
        loanDate = new java.util.Date();
    }
    
    // Return annualInterestRate
    public double getAnnualInterestRate(){
        return annualInterestRate;
    }
    
    // Set annualInterestRate
    public void setAnnualInterestRate(double annualInterestRate){
        this.annualInterestRate = annualInterestRate;
    }
    
    // Return numberOfYears
    public int getNumberOfYears(){
        return numberOfYears;
    }
    
    //Set a new numberOfYears
    public void setNumberOfYears(int numberOfYears){
        this.numberOfYears = numberOfYears;
    }
    
    //return loan amount
    public double getLoanAmount(){
        return loanAmount;
    }
    
    //Set new loan amount
    public void setLoanAmount(double loanAmount){
        this.loanAmount = loanAmount;
    }
    
    //Find monthly payment
    public double getMonthlyPayment(){
        double monthlyInterestRate = annualInterestRate/1200;
        double monthlyPayment =loanAmount*monthlyInterestRate/(1-(1/Math.pow(1+monthlyInterestRate, numberOfYears *12)));
        return monthlyPayment;
    }
    
    // Fond total payment
    public double getTotalPayment(){
        double totalPayment = getMonthlyPayment()*numberOfYears*12;
        return totalPayment;
    }
    
    //return loan dtae
    public java.util.Date getLoanDate(){
        return loanDate;
    }
    
}
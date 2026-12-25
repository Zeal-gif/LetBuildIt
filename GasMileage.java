/*public class SumNumbers {
    public static void main(String[] arga) {
    
    
    int sum = 0;
    int x = 1;
   
   while (x <= 10){
   
    sum = sum + x;
      x++;
      }
    System.out.print("" the sum is: " + sum) 
    }
}*/




import java.util.Scanner;
    public class GasMileage {
      public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
   int milesDriven = 0;
   int gallonUsed = 0;
   
   System.out.print("enter miles diriven: ");
   int miles = input.nextInt();
   
   while (miles != -1){
   
   System.out.print("enter gallons used: ");
   int gallons = input.nextInt();
   
     double mpg = (double)miles / gallons; 
    System.out.println("enter MPG used for this trip:" + mpg);
    
       milesDriven += miles;
   	gallonUsed += gallons; 
   	
   System.out.print("enter miles diriven: ");
    miles = input.nextInt();
    }
    if (gallonUsed != 0){
      double average = (double) milesDriven / gallonUsed;
      
      System.out.println("the miles driven is " + milesDriven);
      System.out.println("the gallon used is " + gallonUsed);
      System.out.println("the MPG used is " + average);
      }
   }   
	}
	
	
	


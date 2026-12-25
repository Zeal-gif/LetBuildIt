//ch jv 4

/*import java.util.Scanner;
public class StudentScore {
    public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	int sum = 0;
	
	int gradeCounter = 1;
	while(gradeCounter <= 10) {
	    
	    
	 System.out.print("enter number: ");
	 int number = input.nextInt();
	 
	 sum += number;
	 gradeCounter = gradeCounter + 1;
	 
	 
      }
	   int average = sum / 10;
	   System.out.println("the sum is: " + sum);
	System.out.println("the average is: " + average);
    }
}*/




import java.util.Scanner;
public class StudentScore {
    public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	int sum = 0;
	int gradeCounter = 0;
	
	System.out.print("enter number and enter -1 to stop: ");
	 int number = input.nextInt();
	 
	while(number != -1) {
	  sum += number;
	 gradeCounter = gradeCounter + 1;
	 
	  System.out.print("enter num and enter -1 to stop: ");
	    number = input.nextInt();  
	
	}
  if (gradeCounter != 0){
        double average = (double)sum / gradeCounter;
        
	    System.out.println("the sum is: " + sum);
	    System.out.println("the average is: " + average);
	
    }
  else {
      System.out.println("bonus to the teacher");
  
  }  
}
}






//student passed or failed

import java.util.Scanner;
public class StudentScore {
    public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	

int passes = 0;
int failures = 0;
int counter = 1;

while (counter <= 10) {
System.out.print("enter result: ");
	 int result = input.nextInt();
	 
if (result == 1) {
  passed  += 1;
 } 
else{
failures += 1;
}
counter = += 1;
}
system.out.println("number of passes" + passed);
system.out.println("number of failures" + failures);

}
 if (result > 8) {
system.out.println("bonus to instructor!");
}
}
}

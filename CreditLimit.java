import java.util.Scanner;
public class CreditLimit {
    public static void main(String [] args){
      Scanner input = new Scanner(System.in);
      
      //int new balanace;
      
      System.out.print("acount number: ");
      int accuntNumber = input.nextInt();
      
      System.out.print("beginnihg balance: ");
      int beginningBalance = input.nextInt();
      
      System.out.print("charges: ");
      int charges = input.nextInt();
      
      System.out.print("credits: ");
      int credits = input.nextInt();
      
      System.out.print("credit limit: ");
      int creditLimit = input.nextInt();
      
      int newBalance = beginningBalance + charges - credits;
      
      System.out.println("new balance: " + newBalance);
      System.out.print("credit limit: " + creditLimit);
     
     
     if (newBalance > creditLimit){
          System.out.println("credit limit exceeded");
      }
   } 
}	

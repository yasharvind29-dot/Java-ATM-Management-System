import java.util.Scanner;
public class main {
   public static void main(String[] args) {
      System.out.println("ATM");
      Scanner sc = new Scanner(System.in);
      int balance = 10000;
      System.out.println(" 1 = FOR CHECKING THE BALANCE");
      System.out.println(" 2 = FOR WITHDRAWAL");
      System.out.println(" 3 = FOR DEPOSIT");
      System.out.println(" 4 = FOR EXIT");
      Boolean bank = true;

      while(bank) {
         System.out.print("ENTER YOUR NUMBER : ");
         int numb = sc.nextInt();
         switch (numb) {
            case 1:
               System.out.println("YOUR BALANCE IS = " + balance);
               break;
            case 2:
               System.out.print("ENTER THE AMOUNT TO WITHDRAW = ");
               int amount = sc.nextInt();
               if (balance < amount) {
                  System.out.println("NOT ENOUGH BALANCE");
               } else {
                  balance -= amount;
                  System.out.println("YOU WITHDRAWED = " + amount);
                  System.out.println("YOUR BALANCE IS = " + balance);
               }
               break;
            case 3:
               System.out.print("ENTER THE AMOUNT TO DEPOSIT = ");
               int amount2 = sc.nextInt();
               balance += amount2;
               System.out.println("YOUR BALANCE IS = " + balance);
               break;
            case 4:
               System.out.println("THANK YOU");
               sc.close();
               bank = false;
               break;
            default:
               System.out.print("ENTER THE VALID NUMBER");
               bank = false;
         }
      }

   }
}

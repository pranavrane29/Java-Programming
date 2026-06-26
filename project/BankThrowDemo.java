import java.util.Scanner;

class BankThrowDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int balance = 5000;
        int withdraw;

        System.out.println("Your balance is: " + balance);
        System.out.println("Enter amount to withdraw:");
        withdraw = sc.nextInt();

        try
        {
            if(withdraw > balance)
            {
                throw new ArithmeticException("Insufficient Balance!");
            }
            

            balance = balance - withdraw;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        sc.close(); 
    }
        catch(ArithmeticException ae)
        {
            System.out.println("Exception: " + ae.getMessage());
        }

        System.out.println("Transaction finished");
   sc.close();
    }
}
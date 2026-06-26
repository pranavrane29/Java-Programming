import java.util.Scanner;
import java.util.InputMismatchException;

class TryWithMultipleCatchBlocks
{
    public static void main(String ar[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {10, 20, 30, 40, 50};
        int a, b, c, ind;

        System.out.println("main starts");

        try
        {
            System.out.println("Enter 2 integers");
            a = sc.nextInt();
            b = sc.nextInt();

            System.out.println("Performing Division");
            c = a / b;
            System.out.println("Division is : " + c);

            System.out.println("Enter index number");
            ind = sc.nextInt();

            System.out.println("Element at requested index is : " + arr[ind]);
        }

        catch(InputMismatchException ime)
        {
            System.out.println("Invalid Input is provided");
        }

        catch(ArithmeticException ae)
        {
            System.out.println("Cannot Divide by ZERO");
        }

        catch(ArrayIndexOutOfBoundsException aiob)
        {
            System.out.println("Invalid Array Index is provided");
        }

        System.out.println("Out of all try-catch blocks");
        System.out.println("main ends");
    sc.close();
    }
}

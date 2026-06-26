import java.util.Scanner;

class TryCatchFinallyDemo
{
    public static void main(String ar[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {10, 20, 30, 40, 50};
        int ind;

        System.out.println("main starts");

        try
        {
            System.out.println("Enter index number");
            ind = sc.nextInt();
            System.out.println("Element at specified index is : " + arr[ind]);
        }
        catch(ArrayIndexOutOfBoundsException aiob)
        {
            System.out.println("Invalid index number is provided");
        }
        finally
        {
            System.out.println("finally block executes");
        }
        System.out.println("main ends");

        sc.close();
    }
}
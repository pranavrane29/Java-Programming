class ExceptionHandlingDemo
{
    public static void main(String ar[])
    {
        System.out.println("main starts");

        int a = 4, b = 0, c;

        try
        {
            c = a / b;
            System.out.println("Division is : " + c);
        }
        catch(ArithmeticException ae)
        {
            System.out.println("Exception is : " + ae);
        }

        System.out.println("main ends");
    }
}
import java.util.*;
class PowerCutException extends Exception {
    public PowerCutException(String msg) {
        super(msg);
    }
}

class DivisionException extends Exception {
    public DivisionException(String msg) {
        super(msg);
    }
}

public class MultiErrorHandlingDemo {
    public static void main(String[] args) throws DivisionException, PowerCutException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Mechanism I: JVM handles division exception");
        System.out.println("Enter two integers for division:");
        int x = sc.nextInt();
        int y = sc.nextInt();

        int result1 = x / y;
        System.out.println("Result (JVM handled case): " + result1);

        System.out.println("\nMechanism II: User-defined division exception");
        System.out.println("Enter two integers for division:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (b == 0) {
           
            throw new DivisionException("User-defined Division Exception: Cannot divide by zero!");
        }
        int result2 = a / b;
        System.out.println("Result (User-defined case): " + result2);

        try {
           
            System.out.println("\nEnter a number in string form:");
            String str = sc.next();
            int num = Integer.parseInt(str); 
            System.out.println("Converted number: " + num);

            System.out.println("\nEnter a positive number:");
            int pos = sc.nextInt();
            if (pos < 0) {
                throw new IllegalArgumentException("Number must be positive!");
            }
            System.out.println("Positive number entered: " + pos);

      
            System.out.println("\nSimulating power cut... enter Y to simulate:");
            String choice = sc.next();
            if (choice.equalsIgnoreCase("Y")) {
                throw new PowerCutException("Power cut occurred! Program interrupted.");
            }

            System.out.println("Program executed successfully without power cut.");
        }
        catch (NumberFormatException nfe) {
            System.out.println("Error: Invalid string format for number.");
        }
        catch (IllegalArgumentException iae) {
            System.out.println("Error: " + iae.getMessage());
        }
        catch (PowerCutException pce) {
            System.out.println("Error: " + pce.getMessage());
        }
        finally {
            System.out.println("\nFinally block executed — cleanup done.");
             sc.close();
        }

        System.out.println("Program ends.");
    }
}
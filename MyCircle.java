import java.util.*;

class Circle {
    int radius;
    float perimeter;
    float area;
}

class MyCircle {
    public static void main(String args[]) {
        final float pi = 3.14f;

        Circle c = new Circle();
        Scanner s = new Scanner(System.in);

        System.out.print("Enter radius: ");
        c.radius = s.nextInt();

        c.perimeter = 2.0f * pi * (float) c.radius;
        c.area = pi * (float) (c.radius * c.radius);

        System.out.println("Perimeter: " + c.perimeter);
        System.out.println("Area: " + c.area);
            s.close();
    }
    
}
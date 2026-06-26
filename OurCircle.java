import java.util.Scanner;

class Circle {
    int radius;
    float perimeter;
    float area;

    void input() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter radius: ");
        radius = s.nextInt();

        s.close();
    }

    void calculate() {
        final float pi = 3.14f; 
        perimeter = 2.0f * pi * radius;
        area = pi * radius * radius;
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Area: " + area);
    }
}

class OurCircle {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.input();
        c.calculate();
    }
}

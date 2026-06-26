 
class Vector {
    int value;  

    Vector(int value) {
        this.value = value;
    }

    void display() {
        System.out.println("Vector value = " + value);
    }

    public static void main(String[] args) {
    
        Vector v = new Vector(10);
        v.display();
        System.out.println("Double of value = " + (v.value * 2));
        System.out.println("Square of value = " + (v.value * v.value));
    }
}
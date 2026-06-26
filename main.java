interface Animal {
    void sound();      // abstract method
    void eat();
}class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats food");
    }
}public class main {
    public static void main(String[] args) {
        Animal myDog = new Dog(); // interface reference
        myDog.sound();
        myDog.eat();
    }
}

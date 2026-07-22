public class AnimalTest {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();

        a.makeSound();
        d.makeSound();
        System.out.println();
        
        Animal a2 = new Dog();
        a2.makeSound();
    }
}

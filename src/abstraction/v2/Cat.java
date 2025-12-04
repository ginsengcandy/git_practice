package abstraction.v2;

public class Cat extends Animal{
    @Override
    public void eat(){
        System.out.println("Chop Chop");
    }
    public void move(){
        System.out.println("Cat move");
    }
    @Override
    public void makeSound(){
        System.out.println("meow");
    }
}

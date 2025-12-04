package abstraction.v1;

public class Cat implements Animal{
    @Override
    public void eat() {
        System.out.println("cat eat");
    }

    @Override
    public void move() {
        System.out.println("cat move");
    }

    @Override
    public void sleep() {
        System.out.println("cat sleep");
    }

    @Override
    public void exist() {
        System.out.println("cat exist");
    }

    @Override
    public void breathe() {
        System.out.println("cat breathe");
    }

    @Override
    public void reproduce() {
        System.out.println("cat reproduce");
    }

    @Override
    public void die() {
        System.out.println("cat dies");
    }
}

package abstraction.v2;

public class Animal extends LifeForm{
    public void eat(){ //동물은 먹는다
        System.out.println("Animal eat");
    }
    public void sleep(){ //동물은 잠을 잔다
        System.out.println("Animal sleep");
    }
    public void move(){ //동물은 움직인다
        System.out.println("Animal move");
    }
    public void makeSound(){ //동물은 소리를 낸다
        System.out.println("으르렁");
    }
}

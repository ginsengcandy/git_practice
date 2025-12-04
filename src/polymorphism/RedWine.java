package polymorphism;

public class RedWine implements Grape {

    @Override
    public void ripe() {
        System.out.println("적포도가 익습니다");
    }

    @Override
    public void ferment() {
        System.out.println("적포도가 발효됩니다");
    }

    public void bitter(){
        System.out.println("레드와인은 쌉싸름합니다");
    }

}

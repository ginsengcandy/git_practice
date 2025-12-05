package polymorphism;

public class Champagne implements Grape{
    @Override
    public void ferment() {
        System.out.println("샴페인용 포도가 발효됩니다");
    }

    @Override
    public void ripe() {
        System.out.println("샴페인용 포도가 익습니다");
    }

    //자식 클래스 고유 메서드
    public void sparkle(){
        System.out.println("샴페인은 톡 쏩니다");
    }
}

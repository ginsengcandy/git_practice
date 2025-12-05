package polymorphism;

public class WhiteWine implements Grape{

    @Override
    public void ferment() {
        System.out.println("청포도가 발효됩니다");
    }

    @Override
    public void ripe() {
        System.out.println("청포도가 익습니다");
    }

    //자식 클래스 고유 메서드
    public void sweet(){
            System.out.println("화이트와인은 달콤합니다");
        }
}

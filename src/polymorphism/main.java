package polymorphism;

public class main {
    static void main(String[] args) {
        //Interface 과일 - 익는다(ripe)
        //Interface 포도 - 발효된다(ferment)
        //Class 레드와인 - 쓰다(bitter)
        Grape redgrape = new RedWine();
        Grape whitegrape = new WhiteWine();
        Grape champgrape = new Champagne();

//        redgrape.bitter(); //자식 클래스 고유의 메서드 사용 불가
//        whitegrape.sweet(); //자식 클래스 고유의 메서드
//        champgrape.sparkle(); //자식 클래스 고유의 메서드

        redgrape.ripe();
        whitegrape.ripe();
        champgrape.ripe();
        redgrape.ferment();
        whitegrape.ferment();
        champgrape.ferment();

        //Class 화이트와인 - 달다(sweet)
        //Class 샴페인 - 톡 쏘다 (sparkle)
    }
}

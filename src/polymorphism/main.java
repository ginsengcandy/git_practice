package polymorphism;

public class main {
    static void main(String[] args) {
        Grape grape1 = new RedWine(); //upcasting
        Grape grape2 = new WhiteWine(); //upcasting
        Grape grape3 = new Champagne(); //upcasting

//        grape1.bitter(); //upcasting : 자식 클래스 고유의 메서드 사용 불가
//        grape2.sweet(); //upcasting : 자식 클래스 고유의 메서드
//        grape3.sparkle(); //upcasting : 자식 클래스 고유의 메서드

        grape1.ripe();
        grape2.ripe();
        grape3.ripe();
        grape1.ferment();
        grape2.ferment();
        grape3.ferment();

//      올바른 다운캐스팅
        RedWine redwine = (RedWine) grape1;
        WhiteWine whitewine = (WhiteWine) grape2;
        Champagne champagne = (Champagne) grape3;

        redwine.bitter();
        whitewine.sweet();
        champagne.sparkle();

//        다운캐스팅 시 주의 : 잘못된 다운캐스팅은 컴파일러가 잡을 수 없고, 런타임에 오류 발생
//        RedWine redwine2 = (RedWine) whitegrape; //whitegrape는 line 22에서 WhiteWine으로 cast됨
//        redwine2.bitter();
        if(grape2 instanceof RedWine) {
            RedWine redwine2 = (RedWine) grape1;
            redwine2.ripe();
        } else
            System.out.println("RedWine 타입이 아닙니다");

        //다형성 활용하기
        Grape[] grapes = {new RedWine(), new WhiteWine(), new Champagne()};
        for(Grape grape : grapes) {
            grape.ripe();
        }
    }
}

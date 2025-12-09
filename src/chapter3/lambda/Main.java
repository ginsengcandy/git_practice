package chapter3.lambda;

public class Main {
    static void main(String[] args) {
        //2. 람다 표현식 : 더 짧은 표현으로 익명 클래스 기능을 대체
        //익명 클래스 Calculator는 단 하나의 추상 메서드를 가진다. 이는 a, b를 받아 a+b를 return하는 메서드이다.
        //a,b의 타입은 인터페이스를 참조하라.
        Calculator calculator = (a,b) -> a+b;
        //위 식을 자동으로 아래 코드로 변환하여 인식 : 인터페이스가 사용하는 곳에서, 더 짧게 구현됨
//        Calculator calculator = new Calculator(){
//            @Override
//            public int sum(int a , int b){}
//        };
        System.out.println(calculator.sum(10,9));
    }
}

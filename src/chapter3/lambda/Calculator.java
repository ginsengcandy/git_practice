package chapter3.lambda;

//익명 클래스를 대체하는 람다 표현식을 구현하기 위해서, 인터페이스를
//함수형 인터페이스로 만들어야 한다.

@FunctionalInterface
public interface Calculator {
    int sum(int a , int b);
}

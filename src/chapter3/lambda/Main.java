package chapter3.lambda;

public class Main {
    static void main(String[] args) {
        //1. 익명 클래스 : 인터페이스의 구현이 별도의 클래스가 아닌 사용될 곳에서 필요할 때 이루어지는 것.
        Calculator calculator = new Calculator(){ //선 인스턴스화
            @Override //인스턴스화를 위한 구현 내용
            public int sum(int a , int b){
                return a+b;
            }
        };
        System.out.println(calculator.sum(1,9));
    }
}

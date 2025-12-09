package chapter3.lambda;

public class Main {
    static void main(String[] args) {
        //3. 익명 클래스 또는 람다식을 메서드의 매개변수로 전달하는 방법
            //3-3. 람다식을 직접 매개변수로 전달
            //람다식 자체가 구현체 역할을 대신할 수 있다!
        int result = calculate(5,5,(a,b)->a+b);
        System.out.println(result);
    }
    //main(String[] args) 함수와 별개로 존재
    // 구현체를 받고, 구현체의 메서드를 이용하는 메서드 생성
    public static int calculate(int a, int b, Calculator calculator){
        return calculator.sum(a,b);
    }
}

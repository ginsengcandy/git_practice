package chapter3.lambda;

public class Main {
    static void main(String[] args) {
        //3. 익명 클래스 또는 람다식을 메서드의 매개변수로 전달하는 방법
            //3-2. 람다식을 변수에 담아 매개변수로 전달
        Calculator cal2 = (a,b) -> a+b;
        int result = calculate(4,4,cal2);
        System.out.println(result);
    }
    //main(String[] args) 함수와 별개로 존재
    // 구현체를 받고, 구현체의 메서드를 이용하는 메서드 생성
    public static int calculate(int a, int b, Calculator calculator){
        return calculator.sum(a,b);
    }
}

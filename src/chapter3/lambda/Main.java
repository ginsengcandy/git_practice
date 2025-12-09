package chapter3.lambda;

public class Main {
    static void main(String[] args) {
        Calculator calculator = new Calculator(){
            @Override
            public int sum(int a , int b){
                return a+b;
            }
        };
        System.out.println(calculator.sum(1,1));
    }
}

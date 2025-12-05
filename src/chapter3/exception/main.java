package chapter3.exception;

public class main {
    static void main(String[] args) {
        //unexpected exception
//        int num = 10/0;
//        System.out.println("num = " + num);
//        System.out.println("프로그램 종료");

        //의도적인 예외 - throw
//        int age = 10;
//        if(age<18){
//            throw new IllegalArgumentException("미성년자는 접근할 수 없습니다");
//        }
        //3. 언체크 예외 호출
        ExceptionPractice exceptionpractice = new ExceptionPractice();
//        try{
//            exceptionpractice.callUncheckedException();
//        } catch(RuntimeException e){
//            System.out.println("Unchecked exception addressed");
//        }
        //4. 체크 예외 호출
        exceptionpractice.callCheckedException();
        System.out.println("프로그램 종료");
    }
}

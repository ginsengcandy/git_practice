package chapter3.exception;

public class ExceptionPractice {
    //1. unchecked exception example
    public void callUncheckedException(){
        if(true){
            System.out.println("Unchecked exception occurred");
            throw new RuntimeException();
        }
//        try{//아래 경우에서 예외가 발생할 거야
//            if(true){
//                System.out.println("Unchecked exception occurred");
//                throw new RuntimeException();
//            }
//        } catch(RuntimeException e){ //RuntimeException은 이렇게 처리해, 여기선 e라고 부를게
//            System.out.println("Unchecked Exception addressed");
//        }
    }
    //2. checked exception example
    public void callCheckedException(){
        try{
            if(true){
                System.out.println("Checked exception occurred");
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception addressed");
        }
    }
}

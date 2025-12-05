package chapter3.exceptionpractice;
import java.util.Scanner;


public class Login_Exception {
    public void test(){
        while(true){
            Scanner scanner =  new Scanner(System.in);
            System.out.print("아이디를 입력하세요 : ");
            String id = scanner.nextLine();
            System.out.print("패스워드를 입력하세요: ");
            String pw = scanner.nextLine();
            try{
                if((id.equals("abcd"))&&(pw.equals("1234"))){
                    System.out.println("로그인 성공. 창을 이동합니다");
                    break;
                } else {
                    throw new Exception();
                }
            } catch (Exception e){
                System.out.println("로그인 실패! 아이디 또는 비밀번호가 잘못되었습니다.");
            }
        }
    }
}

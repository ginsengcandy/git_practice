package chapter3.exceptionpractice;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        while(true){
            System.out.print("아이디를 입력하세요 : ");
            String id = scanner.nextLine();
            System.out.print("패스워드를 입력하세요: ");
            String pw = scanner.nextLine();
            try{
                LoginException login = new LoginException();
                login.test(id,pw);
                break;
            } catch (Exception e){
                System.out.println("로그인 실패! 아이디 또는 비밀번호가 잘못되었습니다.");
            }
        }
        System.out.println("로그인 성공");
    }
}

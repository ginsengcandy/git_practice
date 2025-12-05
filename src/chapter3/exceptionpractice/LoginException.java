package chapter3.exceptionpractice;
//import java.util.Scanner;


public class LoginException {
    public static void test(String id, String pw) throws Exception{
                if(!(id.equals("abcd"))||!(pw.equals("1234"))){
                    throw new Exception();
                }
    }
}

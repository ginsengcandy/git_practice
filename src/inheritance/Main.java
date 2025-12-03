package inheritance;

public class Main {
    static void main(String[] args) {
        //Parent parent = new Parent(); 추상클래스는 구현할 수 없음
        Child child = new Child() ;
        child.superExample();
        child.introduceFamily();
        //parent.introduceFamily(); 추상클래스 구현 불가
    }
}

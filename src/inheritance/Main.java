package inheritance;

public class Main {
    static void main(String[] args) {
        Parent parent = new Parent();
        Child child = new Child() ;
        child.superExample();
        child.introduceFamily();
        parent.introduceFamily();
    }
}

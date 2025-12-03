package inheritance;

public class Child extends Parent{
    public Child() {
        super(); //부모클래스 생성자 먼저 호출해야 함
    }
    private String familyName = "Kim";
    public void superExample(){
        System.out.println("Child FamilyName : " + familyName);
        System.out.println("Inherited FamilyName : " + super.familyName);
    }
    @Override
    public void introduceFamily(){
        System.out.println("저희 가문의 이름은 " + super.familyName + "이에요.");
    }
}

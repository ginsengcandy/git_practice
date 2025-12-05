package inheritance;

abstract class Parent {
    protected String familyName = "Spartan";
    public int honor = 10;
    abstract void introduceFamily(); //추상 메서드는 본문을 가질 수 없음
}

/*추상클래스와 인터페이스 차이점
- 계층적 구조 표현은 상속이 더 용이
- 인터페이스는 인스턴스 변수 선언 불가
- 계층적 구조 표현 & 공통 속성/기능 재사용 시에는 추상클래스가 더 적합
 */

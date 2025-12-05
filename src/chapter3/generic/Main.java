package chapter3.generic;

public class Main {
    static void main(String[] args) {
        //1. 재사용 불가
        Box box = new Box(100);
//        new Box("ABC");
//        new Box(0.1);

        //2. 낮은 타입 안정성
        ObjectBox strBox =  new ObjectBox("ABC");
        ObjectBox intBox = new ObjectBox(100);

        //item을 활용하기 위해선 다운캐스팅 필요
        Object item = (String) strBox.getItem();
        System.out.println("strBox = " + item);

//        String item2 = (String) intBox.getItem();
        //제네릭 활용
        // 1. 재사용성 보장 (타입소거 : T -> Object)
        GenericBox<String> strGBox = new GenericBox<String>("ABC");
        GenericBox<Integer> intGBox = new GenericBox<Integer>(100);
        GenericBox<Double> doubleGBox = new GenericBox<Double>("0.1");

        // 2. 타입 안정성 보장 (타입소거 : 자동으로 downcasting 삽입)
        String strGBoxItem = strGBox.getItem();
        System.out.println("strGBoxItem = " + strGBoxItem);
        Integer intGBoxItem = intGBox.getItem();
        System.out.println("intGBoxItem = " + intGBoxItem);
        Double doubleGBoxItem = doubleGBox.getItem();
        System.out.println("doubleGBoxItem = " + doubleGBoxItem);

    }
}

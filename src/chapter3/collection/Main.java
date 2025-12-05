package chapter3.collection;
import java.util.*;

public class Main {
    static void main(String[] args) {
        //배열의 한계
        //선언과 동시에 길이 설정 필요
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        //배열의 정적인 특징의 한계
//        numbers[3] = 40;
        ArrayList<Integer> arrayList = new ArrayList<>();//<> 내부 생략 가능
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);

        //ArrayList 활용
        ArrayList<String> names = new ArrayList<>();
        //데이터 추가
        names.add("Spartan");
        names.add("Isaac");
        names.add("Steve");
        names.add("1");
        names.add("2");

        //순서 보장
        System.out.println("names = " + names);

        // 중복 데이터 허용
        names.add("Spartan");
//        System.out.println("names = " + names);

        //데이터 단건 조회
        String name1 = names.get(0); //인덱스 번호 입력
        System.out.println(name1);

        //데이터 삭제
        names.remove("Steve");
        System.out.println("names = " + names);

        //Hashset 사용 방법
        HashSet<String> uniqueNames = new HashSet<>();
        uniqueNames.add("Spartan");
        uniqueNames.add("Steve");
        uniqueNames.add("Isaac");
        uniqueNames.add("1");
        uniqueNames.add("2");

        //순서를 보장하지 않음
        System.out.println("uniqueNames = " + uniqueNames);
//        uniqueNames.add("Spartan");
//        System.out.println("uniqueNames = " + uniqueNames);
        //제거 가능
        uniqueNames.remove("Spartan");
        System.out.println("uniqueNames = " + uniqueNames);

        //HashMap 활용
        //<키("")-값(0)> 구조로 저장
        HashMap<String, Integer> memberMap = new HashMap<>();
        memberMap.put("Spartan", 15);
        memberMap.put("Isaac", 20);
        memberMap.put("Tom", 15);
        memberMap.put("Steve", 15);
        memberMap.put("Liam", 27);

        //순서 보장 x
        System.out.println("memberMap = " + memberMap);

        // 키 중복 불가: 값 덮어쓰기 발생
        memberMap.put("Liam", 17);
        System.out.println("memberMap = " + memberMap);

        //단건 조회(Key로 접근)
        Integer spartanNum = memberMap.get("Spartan");
        System.out.println("spartanNum = " + spartanNum);

        //삭제
        memberMap.remove("Spartan");
        System.out.println("memberMap = " + memberMap);

        //키 확인
        Set<String> keySet = memberMap.keySet(); //HashMap의 keySet()메서드 - 컬렉션 형태로 내보냄. 단 고유값이므로 Set Collection
        System.out.println("keySet = " + keySet);

        //값 확인
        Collection<Integer> values = memberMap.values(); //고유하지 않은 값이므로 Collection으로 내보냄
        System.out.println("values = " + values);
    }
}

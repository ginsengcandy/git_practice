package chapter3.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>(List.of(1,2,3,4,5));

        //for 명령형 스타일 : 각 요소 * 10 처리
        List<Integer> ret1 = new ArrayList<>();
        for(Integer num : arrayList){
            Integer multipliedNum = num * 10;
            ret1.add(multipliedNum);
        }
        System.out.println("ret1 = " + ret1);
        //stream 선언형 스타일: 각 요소*10 처리
        //데이터 파이프라인과 동일한 로직 : 데이터 수집 및 저장 -> 데이터 처리 -> 데이터 표시
        List<Integer> ret2 = arrayList.stream() //대상을 스트림으로 변환 -> 대상.stream()
                .map(num -> num*10) //변환된 대상의 각 요소에 어떤 처리를 할 것인지 -> .map(람다 표현식)
                .collect(Collectors.toList()); //어떤 형태로 표시할 것인지 -> .collect(Collectors.toList())
        System.out.println("ret2 = " + ret2);

        //1. 익명클래스를 직접 만들어 변수에 담아 매개변수로 전달
        Function<Integer, Integer> function = new Function<>(){ //Function이라는 인터페이스를 익명 클래스로 구현
            @Override
            public Integer apply(Integer integer) {
                return integer*10;
            }
        };
        List<Integer> ret3 = arrayList.stream() //대상을 스트림으로 변환 -> 대상.stream()
                //map()의 매개변수로 넣을 수 있는 클래스는 Function 인터페이스 구현체이므로,
                //Function 인터페이스를 익명클래스로 구현하여 추상 메서드 apply를 재정의하고,
                //재정의된 Function 익명 클래스로부터 만들어진 function이라는 객체를 map()의 매개변수로 넣을 수 있다.
                .map(function) //변환된 대상의 각 요소에 어떤 처리를 할 것인지 -> .map(람다 표현식)
                .collect(Collectors.toList()); //어떤 형태로 표시할 것인지 -> .collect(Collectors.toList())
        System.out.println("ret3 = " + ret3);

        //2. 람다식을 만들어서 변수에 담아 매개변수로 전달
        // 익명클래스 구현체를 람다 표현식으로 대체
        Function<Integer, Integer> functionLambda = (num -> num*10);

        List<Integer> ret4 = arrayList.stream() //대상을 스트림으로 변환 -> 대상.stream()
                .map(functionLambda) //변환된 대상의 각 요소에 어떤 처리를 할 것인지 -> .map(람다 표현식)
                .collect(Collectors.toList()); //어떤 형태로 표시할 것인지 -> .collect(Collectors.toList())
        System.out.println("ret4 = " + ret4);

        //3. 람다식을 직접 매개변수로 전달
        List<Integer> ret5 = arrayList.stream() //대상을 스트림으로 변환 -> 대상.stream()
                .map(num -> num*10) //변환된 대상의 각 요소에 어떤 처리를 할 것인지 -> .map(람다 표현식)
                .collect(Collectors.toList()); //어떤 형태로 표시할 것인지 -> .collect(Collectors.toList())
        System.out.println("ret5 = " + ret5);

        //4. 중간 연산 함께 사용하는 방법(filter(), map())
        //요구사항 : 리스트에서 짝수를 찾아서 * 10
        // 1) 짝수 찾기
        // 2) * 10 하기
        List<Integer> ret6 = arrayList.stream() // 1. 데이터 흐름 준비 (1,2,3,4,5)
                .filter(num -> num % 2 == 0) //2. 중간 연산 등록 (짝수 찾기)
                .map(num-> num*10) //3. 중간 연산 등록 (* 10)
                .collect(Collectors.toList());
        System.out.println("ret6 = " + ret6);

    }
}

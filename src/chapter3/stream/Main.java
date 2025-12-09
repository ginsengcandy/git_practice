package chapter3.stream;

import java.util.ArrayList;
import java.util.List;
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
                .map(num -> num*11) //변환된 대상의 각 요소에 어떤 처리를 할 것인지 -> .map(람다 표현식)
                .collect(Collectors.toList()); //어떤 형태로 표시할 것인지 -> .collect(Collectors.toList())
        System.out.println("ret2 = " + ret2);
    }
}

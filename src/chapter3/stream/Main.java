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
        List<Integer> ret2 = arrayList.stream().map(num->num*10).collect(Collectors.toList());
        System.out.println("ret2 = " + ret2);
    }
}

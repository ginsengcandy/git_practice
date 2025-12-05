package chapter3.optional;

import java.util.Optional;

public class Main {
    static void main(String[] args) {
        Camp camp = new Camp();
        Student steve = new Student("Steve");
        camp.setStudent(steve);

        //Optional 객체 활용
        Optional<Student> studentOptional = camp.getStudent();
        boolean flag = studentOptional.isPresent();

        if(flag){
            Student student = studentOptional.get();
            String studentName = student.getName();
            System.out.println("studentName = " + studentName);
        }
        else{
            System.out.println("학생 데이터가 없습니다");
        }
        // 1. student = null
//        Student student = camp.getStudent();
//        System.out.println("student = " + student); //학생이 존재하지 않음
//
//        //직접적인 null 처리
//        String studentName;
//        if(student!=null) {
//            studentName = student.getName();
//        }
//        else
//            studentName = "등록된 학생이 아닙니다";
//        System.out.println("studentName = " + studentName);
        // 2. nullPointerException
//        String studentName = student.getName();
//        System.out.println("studentName = " + studentName);
    }
}

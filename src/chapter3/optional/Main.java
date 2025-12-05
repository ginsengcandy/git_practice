package chapter3.optional;

public class Main {
    static void main(String[] args) {
        Camp camp = new Camp();
        Student steve = new Student("Steve");
        camp.setStudent(steve);
        // 1. student = null
        Student student = camp.getStudent();
        System.out.println("student = " + student); //학생이 존재하지 않음

        //직접적인 null 처리
        String studentName;
        if(student!=null) {
            studentName = student.getName();
        }
        else
            studentName = "등록된 학생이 아닙니다";
        System.out.println("studentName = " + studentName);
        // 2. nullPointerException
//        String studentName = student.getName();
//        System.out.println("studentName = " + studentName);
    }
}

package chapter3.optional;

import java.util.Optional;

public class Camp {
    //속성
    private Student student;
    //생성자
    //기능
    public Optional<Student> getStudent(){
        return Optional.ofNullable(student); //student 객체를 감싸서 Optional 객체를 만듦. 해당 코드가 실행되는 시점에
        // student가 null이면 Optional이 null을 감싸서, Student면 student를 감싼 Optional 객체가 반환됨
    }
    public void setStudent(Student student){
        this.student=student;
    }
}

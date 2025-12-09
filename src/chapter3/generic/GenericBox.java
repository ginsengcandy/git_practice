package chapter3.generic;

public class GenericBox<T>{
    //속성
    private T item;

    //생성자
    public GenericBox(T item){
        this.item = item;
    }

    public T getItem(){
        return item;
    }
}

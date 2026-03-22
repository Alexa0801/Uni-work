package model.adts;

import model.exceptions.ADTException;

public interface MyIStack<T> {
    void push(T val);
    T pop() throws ADTException;
    boolean isEmpty();
    String toString();
    public java.util.List<T> getStack();
    T peek();
    MyIStack<T> copy();
}

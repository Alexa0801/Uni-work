package model.adts;

import model.exceptions.ADTException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class MyStack<T> implements MyIStack<T>, Iterable<T> {
    private final Stack<T> stack;

    public MyStack() {
        this.stack = new Stack<>();
    }

    @Override
    public void push(T val) {
        stack.push(val);
    }

    @Override
    public T pop() throws ADTException {
        if(stack.isEmpty())
            throw new ADTException("Can't pop on empty stack");
        return stack.pop();
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = stack.size() - 1; i >= 0; i--) {
            sb.append(stack.get(i)).append("\n");
        }
        return sb.toString();
    }

    @Override
    public List<T> getStack() {
        List<T> copy = new ArrayList<>(stack.size());
        for (int i = stack.size() - 1; i >= 0; i--) {
            copy.add(stack.get(i));
        }
        return copy;
    }

    @Override
    public T peek() {
        return stack.peek();
    }

    @Override
    public MyIStack<T> copy() {
        MyIStack<T> copyStack = new MyStack<>();
        for(T elem : stack)
            copyStack.push(elem);
        return copyStack;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = stack.size() - 1;

            @Override
            public boolean hasNext() {
                return index >= 0;
            }

            @Override
            public T next() {
                return stack.get(index--);
            }
        };
    }
}

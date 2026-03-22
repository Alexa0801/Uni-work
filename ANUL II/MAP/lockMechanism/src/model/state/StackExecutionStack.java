package model.state;

import model.adts.MyStack;
import model.exceptions.ADTException;
import model.statement.Statement;

import java.util.LinkedList;
import java.util.List;

public class StackExecutionStack implements ExecutionStack {
    private final MyStack<Statement> stack = new MyStack<>();

    @Override
    public void push(Statement statement) {
        stack.push(statement);
    }

    @Override
    public Statement pop() throws ADTException {
        return stack.pop();
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString(){
        return stack.toString();
    }

    @Override
    public List<Statement> getStack() {
        return new LinkedList<>(stack.getStack());
    }

}

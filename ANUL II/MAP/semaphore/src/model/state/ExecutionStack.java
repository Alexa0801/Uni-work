package model.state;

import model.exceptions.ADTException;
import model.statement.Statement;

import java.util.List;

public interface ExecutionStack {
    void push(Statement statement);
    Statement pop() throws ADTException;
    boolean isEmpty();
    String toString();
    public List<Statement> getStack();

}

package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

import java.util.Objects;

public final class CompoundStatement implements Statement {
    private final Statement first;
    private final Statement second;

    public CompoundStatement(Statement first, Statement second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public ProgramState execute(ProgramState state) {
        var stack = state.executionStack();
        stack.push(second);
        stack.push(first);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new CompoundStatement(
                first.deepCopy(),
                second.deepCopy()
        );
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        MyIDict<String, Type> typeEnv1 = first.typeCheck(typeEnv);
        MyIDict<String, Type> typeEnv2 = second.typeCheck(typeEnv1);
        return typeEnv2;
    }

    public Statement first() {
        return first;
    }

    public Statement second() {
        return second;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (CompoundStatement) obj;
        return Objects.equals(this.first, that.first) &&
                Objects.equals(this.second, that.second);
    }

    @Override
    public String toString() {
        return first.toString() + ";\n " + second.toString();
    }

}

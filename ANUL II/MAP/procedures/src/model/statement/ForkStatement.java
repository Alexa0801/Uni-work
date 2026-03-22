package model.statement;

import model.adts.MyIDict;
import model.adts.MyIStack;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.state.StackExecutionStack;
import model.state.SymbolTable;
import model.type.Type;

import java.util.Objects;
import java.util.Stack;

public class ForkStatement implements Statement{
    private final Statement innerStatement;

    public ForkStatement(Statement statement) {
        this.innerStatement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) {

        StackExecutionStack executionStack = new StackExecutionStack();
        executionStack.push(innerStatement);
        Stack<SymbolTable> symbolTableClone = state.cloneSymbolTableStack();

        return ProgramState.newInstance(
                executionStack, symbolTableClone, state.out(), state.fileTable(), state.heap(), state.procedureTable());
    }
    @Override
    public Statement deepCopy() throws ADTException {
        return new ForkStatement(innerStatement.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        innerStatement.typeCheck(typeEnv.deepCopy());
        return typeEnv;
    }

    public Statement getInnerStatement() {
        return innerStatement;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ForkStatement) obj;
        return Objects.equals(this.innerStatement, that.innerStatement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(innerStatement);
    }

    @Override
    public String toString() {
        return "fork(" + innerStatement + ')';
    }
}

package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.ExecutionException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

import java.util.Objects;

public final class IfStatement implements Statement {
    private final Expression condition;
    private final Statement thenBranch;
    private final Statement elseBranch;

    public IfStatement(Expression condition, Statement thenBranch, Statement elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Value result = condition.evaluate(state.symbolTable(), state.heap());
        if (result instanceof BooleanValue booleanValue) {
            if (booleanValue.getValue()) {
                state.executionStack().push(thenBranch);
            } else {
                state.executionStack().push(elseBranch);
            }
        } else {
            throw new RuntimeException("Condition expression does not evaluate to a boolean.");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new IfStatement(condition.deepCopy(), thenBranch.deepCopy(), elseBranch.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type condType = condition.typeCheck(typeEnv);
        if (!condType.equals(new model.type.Boolean())) {
            throw new MyException("If condition is not a boolean.");
        }
        thenBranch.typeCheck(typeEnv.deepCopy());
        elseBranch.typeCheck(typeEnv.deepCopy());
        return typeEnv;
    }

    public Expression condition() {
        return condition;
    }

    public Statement thenBranch() {
        return thenBranch;
    }

    public Statement elseBranch() {
        return elseBranch;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (IfStatement) obj;
        return Objects.equals(this.condition, that.condition) &&
                Objects.equals(this.thenBranch, that.thenBranch) &&
                Objects.equals(this.elseBranch, that.elseBranch);
    }

    @Override
    public String toString() {
        return "if " + condition + " then: " + thenBranch + " else: " + elseBranch;
    }


}

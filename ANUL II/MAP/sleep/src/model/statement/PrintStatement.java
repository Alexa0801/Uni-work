package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;

import java.util.Objects;

public final class PrintStatement implements Statement {
    private final Expression expression;

    public PrintStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        state.out().add(expression.evaluate(state.symbolTable(), state.heap()));
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new PrintStatement(expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        expression.typeCheck(typeEnv);
        return typeEnv;
    }

    public Expression expression() {
        return expression;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (PrintStatement) obj;
        return Objects.equals(this.expression, that.expression);
    }

    @Override
    public String toString() {
        return "print " + expression.toString();
    }

}

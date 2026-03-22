package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.InvalidTypeException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;
import model.value.StringValue;

import java.util.Objects;

public final class CloseRFileStatement implements Statement {
    private final Expression expression;

    public CloseRFileStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        var value = expression.evaluate(state.symbolTable(), state.heap());
        if (!(value instanceof StringValue)) {
            throw new InvalidTypeException("Type must be String");
        }
        String fileName = ((StringValue) value).getValue();
        state.fileTable().closeFile(fileName);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new CloseRFileStatement(expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type typeExp = expression.typeCheck(typeEnv);
        if (typeExp.equals(new model.type.String())) {
            return typeEnv;
        } else {
            throw new MyException("CloseRFileStatement: Expression is not of StringType.");
        }
    }

    public Expression expression() {
        return expression;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (CloseRFileStatement) obj;
        return Objects.equals(this.expression, that.expression);
    }

    @Override
    public int hashCode() {
        return Objects.hash(expression);
    }

    @Override
    public String toString() {
        return "CloseRFileStatement(" + expression.toString() + ')';
    }

}

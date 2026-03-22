package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

public class NotExpression implements Expression
{
    private final Expression expression;

    public NotExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) throws MyException {
        Value value = expression.evaluate(symTable, heap);
        if (!(value.getType() instanceof model.type.Boolean)) {
            throw new MyException("NotExpression: expression is not of boolean type.");
        }
        boolean boolValue = ((BooleanValue) value).getValue();
        return new BooleanValue(!boolValue);
    }

    @Override
    public Expression deepCopy() {
        return null;
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return null;
    }
}

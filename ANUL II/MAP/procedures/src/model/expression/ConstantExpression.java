package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public record ConstantExpression (Value value) implements Expression{

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) {
        return value;
    }

    @Override
    public String toString(){
        return value.toString();
    }

    @Override
    public Expression deepCopy() {
        return new ConstantExpression(value.deepCopy());
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return value.getType();
    }
}

package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Type;
import model.value.StringValue;
import model.value.Value;

public record VariableExpression (String variableName)implements Expression{

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) throws MyException {
        if(!symTable.isDefined(variableName)){
            throw new MyException("Variable not defined");
        }
        return symTable.lookup(variableName);
    }

    @Override
    public String toString() {
        return variableName;
    }

    @Override
    public Expression deepCopy() {
        return new VariableExpression(new StringValue(variableName).getValue());
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return typeEnv.lookup(variableName);
    }
}

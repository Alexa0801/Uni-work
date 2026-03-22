package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public interface Expression {
    Value evaluate(SymbolTable symTable, Heap heap) throws MyException;
    String toString();
    Expression deepCopy();
    Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException;
}
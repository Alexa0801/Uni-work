package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Reference;
import model.type.Type;
import model.value.ReferenceValue;
import model.value.Value;

public class ReadHeapExpression implements Expression{
    private final Expression expression;

    public ReadHeapExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) throws MyException {
        Value value = expression.evaluate(symTable, heap);
        if(!(value instanceof ReferenceValue)){
            throw new MyException("The rH argument is not a ReferenceValue");
        }
        ReferenceValue refValue = (ReferenceValue) value;
        int address = refValue.getAddress();
        if(!heap.isDefined(address)) {
            throw new MyException("The address is not defined in the heap");
        }
        return heap.read(address);
    }

    @Override
    public Expression deepCopy() {
        return new ReadHeapExpression(expression.deepCopy());
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type type = expression.typeCheck(typeEnv);
        if (type instanceof Reference refType) {
            return refType.getInner();
        } else {
            throw new MyException("The rH argument is not a ReferenceType");
        }
    }

    @Override
    public String toString() {
        return "readHeap(" + expression.toString() + ")";
    }
}

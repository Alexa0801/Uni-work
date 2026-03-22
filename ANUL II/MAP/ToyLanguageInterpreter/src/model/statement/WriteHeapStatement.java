package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.Heap;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Reference;
import model.type.Type;
import model.value.ReferenceValue;
import model.value.Value;

public class WriteHeapStatement implements Statement{
    private final String variableName;
    private final Expression expression;

    public WriteHeapStatement(String variableName, Expression expression) {
        this.variableName = variableName;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        SymbolTable symbolTable = state.symbolTable();
        Heap heap = state.heap();
        if(symbolTable.isDefined(variableName)) {
            if (symbolTable.lookup(variableName).getType() instanceof Reference) {
                ReferenceValue refValue = (ReferenceValue) symbolTable.lookup(variableName);
                if (heap.isDefined(refValue.getAddress())) {
                    Value evaluated = expression.evaluate(symbolTable, heap);
                    if (evaluated.getType().equals(refValue.getLocationType())) {
                        heap.write(refValue.getAddress(), evaluated);
                    } else {
                        throw new MyException("Types do not match");
                    }
                } else {
                    throw new MyException("The address is not defined in the heap");
                }
            }
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new WriteHeapStatement(variableName, expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.lookup(variableName);
        Type exprType = expression.typeCheck(typeEnv);
        if (varType instanceof Reference referenceType) {
            if (referenceType.getInner().equals(exprType)) {
                return typeEnv;
            } else {
                throw new MyException("Types do not match");
            }
        } else {
            throw new MyException("Variable is not of Reference type");
        }
    }

    @Override
    public String toString() {
        return "writeHeap(" + variableName + ", " + expression.toString() + ")";
    }
}

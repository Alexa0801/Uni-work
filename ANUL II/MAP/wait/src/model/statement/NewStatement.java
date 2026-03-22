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

public class NewStatement implements Statement {
    private String variableName;
    private Expression expression;

    public NewStatement(String variableName, Expression expression) {
        this.variableName = variableName;
        this.expression = expression;
    }

    public String getVariableName() {
        return variableName;
    }

    public Expression getExpression() {
        return expression;
    }
    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        SymbolTable symbolTable = state.symbolTable();
        Heap heap = state.heap();
        if (!symbolTable.isDefined(variableName)) {
            throw new MyException("Variable " + variableName + " is not defined");
        }
        if (!(symbolTable.lookup(variableName).getType() instanceof Reference)) {
            throw new MyException("Variable " + variableName + " is not of type RefType");
        }
        Value val = expression.evaluate(symbolTable, heap);
        ReferenceValue variableNameValue = (ReferenceValue) symbolTable.lookup(variableName);
        if (!val.getType().equals(variableNameValue.getLocationType())) {
            throw new MyException("Types do not match");
        }
        int addr = heap.allocate(val);
        symbolTable.update(variableName, new ReferenceValue(addr, val.getType()));
        return null;
    }


    @Override
    public Statement deepCopy() {
        return new NewStatement(variableName, expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.lookup(variableName);
        Type exprType = expression.typeCheck(typeEnv);
        if (varType instanceof Reference referenceType) {
            if (referenceType.getInner().equals(exprType)) {
                return typeEnv;
            } else {
                throw new MyException("NEW statement: right hand side and left hand side have different types");
            }
        } else {
            throw new MyException("NEW statement: variable is not of Reference type");
        }
    }

    @Override
    public String toString() {
        return "new(" + variableName + ", " + expression.toString() + ")";
    }
}

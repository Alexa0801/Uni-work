package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.ExecutionException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.Heap;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;
import model.value.StringValue;
import model.value.Value;

import java.util.Objects;

public final class AssignmentStatement implements Statement {
    private final Expression expression;
    private final String variableName;

    public AssignmentStatement(Expression expression, String variableName) {
        this.expression = expression;
        this.variableName = variableName;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        SymbolTable symbolTable = state.symbolTable();
        Heap heap = state.heap();
        if (!symbolTable.isDefined(variableName)) {
            throw new ExecutionException("Variable not defined");
        }
        Value value = expression.evaluate(symbolTable, heap);
        if (!value.getType().equals(symbolTable.getType(variableName))) {
            throw new ExecutionException("Type mismatch");
        }
        symbolTable.update(variableName, value);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new NewStatement(variableName, expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.lookup(variableName);
        Type exprType = expression.typeCheck(typeEnv);
        if (!varType.equals(exprType)) {
            throw new MyException("Assignment: right hand side and left hand side have different types");
        }
        return typeEnv;
    }

    public Expression expression() {
        return expression;
    }

    public String variableName() {
        return variableName;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (AssignmentStatement) obj;
        return Objects.equals(this.expression, that.expression) &&
                Objects.equals(this.variableName, that.variableName);
    }


    @Override
    public String toString() {
        return variableName + " = " + expression;
    }

}

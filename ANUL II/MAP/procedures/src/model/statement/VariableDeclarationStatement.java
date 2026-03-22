package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

import java.util.Objects;

public final class VariableDeclarationStatement implements Statement {
    private final Type type;
    private final String variableName;

    public VariableDeclarationStatement(Type type, String variableName) {
        this.type = type;
        this.variableName = variableName;
    }

    @Override
    public ProgramState execute(ProgramState state) {
        var symbolTable = state.symbolTable();
        if (symbolTable.isDefined(variableName)) {
            throw new RuntimeException("Variable already defined");
        }
        symbolTable.declareVariable(variableName, type);
        state.getSymbolTableStack().push(symbolTable);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new VariableDeclarationStatement(type, variableName);
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        typeEnv.add(variableName, type);
        return typeEnv;
    }

    public Type type() {
        return type;
    }

    public String variableName() {
        return variableName;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (VariableDeclarationStatement) obj;
        return Objects.equals(this.type, that.type) &&
                Objects.equals(this.variableName, that.variableName);
    }

    @Override
    public String toString() {
        return type + " " + variableName;
    }

}

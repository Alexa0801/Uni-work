package model.statement;

import javafx.util.Pair;
import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.MapSymbolTable;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

import java.util.ArrayList;
import java.util.List;

public class CallStatement implements Statement {

    private final String name;
    private final List<Expression> arguments;

    public CallStatement(String name, List<Expression> arguments) {
        this.name = name;
        this.arguments = arguments;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if (!state.procedureTable().containsKey(name))
            throw new RuntimeException("Procedure " + name + " is not declared");

        Pair<List<String>, Statement> procedureData = state.procedureTable().get(name);
        var formalParameters = procedureData.getKey();
        var actualParameters = arguments;
        if (formalParameters.size() != actualParameters.size())
            throw new RuntimeException("Formal parameter and actual parameter counts don't match");

        var localSymbolTable = new MapSymbolTable();
        for (int i = 0; i < formalParameters.size(); i++) {
            var formalParameter = formalParameters.get(i);
            var actualParameterValue = actualParameters.get(i).evaluate(state.symbolTable(), state.heap());
            localSymbolTable.declareVariable(formalParameter, actualParameterValue.getType());
            localSymbolTable.update(formalParameter, actualParameterValue);
        }

        state.symbolTableStack.push(localSymbolTable);

        state.executionStack().push(new ReturnStatement());
        state.executionStack().push(procedureData.getValue());

        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        List<Expression> argsCopy = new ArrayList<>();
        for (Expression arg : arguments) {
            argsCopy.add(arg.deepCopy());
        }
        return new CallStatement(name, argsCopy);
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        // Minimal: keep env unchanged.
        // (Full checking would require access to procedure signature types.)
        return typeEnv;
    }

    @Override
    public String toString() {
        return "call " + name + "(" + arguments + ")";
    }

    private static class ReturnStatement implements Statement {

        @Override
        public ProgramState execute(ProgramState state) throws ADTException {
            state.symbolTableStack.pop();
            return null;
        }

        @Override
        public Statement deepCopy() throws ADTException {
            return new ReturnStatement();
        }

        @Override
        public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
            return typeEnv;
        }

        @Override
        public String toString() {
            return "return";
        }

    }
}

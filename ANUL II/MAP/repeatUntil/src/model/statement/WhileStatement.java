package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.Heap;
import model.state.ProgramState;
import model.state.SymbolTable;
import model.type.Type;
import model.value.BooleanValue;
import model.value.Value;

public class WhileStatement implements Statement {
    Expression expression;
    Statement statement;

    public WhileStatement(Expression exp, Statement stmt) {
        expression = exp;
        statement = stmt;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new WhileStatement(expression.deepCopy(), statement.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type typeExp = expression.typeCheck(typeEnv);
        if (typeExp.equals(new model.type.Boolean())) {
            statement.typeCheck(typeEnv.deepCopy());
            return typeEnv;
        } else {
            throw new MyException("While condition is not a boolean.");
        }
    }

    @Override
    public String toString() {
        return "while (" + expression + ") execute {" + statement + "}";
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        SymbolTable symbolTable = state.symbolTable();
        Heap heap = state.heap();
        Value value = expression.evaluate(symbolTable, heap);
        if (!(value.getType() instanceof model.type.Boolean))
            throw new MyException("While expression was not evaluated to BoolType!");
        if (((BooleanValue) value).getValue()) {
            state.executionStack().push(this);
            state.executionStack().push(statement);
        }
        return null;
    }
}

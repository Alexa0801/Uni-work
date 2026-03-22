package model.statement;

import javafx.util.Pair;
import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;
import model.value.Value;

import java.util.ArrayList;
import java.util.List;

public class CreateSemaphoreStatement implements Statement{

    private final String var;
    private final Expression expression;

    public CreateSemaphoreStatement(String var, Expression expression) {
        this.var = var;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Value number1 = expression.evaluate(state.symbolTable(), state.heap());
        if(!number1.getType().equals(new model.type.Integer()))
            throw new MyException("CreateSemaphoreStatement: expression is not an integer");
        int number = ((model.value.IntegerValue) number1).getValue();
        List<Integer> emptyList = new ArrayList<>();
        int newLocation = state.semaphoreTable().allocate(new Pair<>(number, emptyList));
        if(state.symbolTable().isDefined(var) && state.symbolTable().lookup(var).getType().equals(new model.type.Integer())){
            state.symbolTable().update(var, new model.value.IntegerValue(newLocation));
        } else {
            throw new MyException("CreateSemaphoreStatement: variable " + var + " is not defined or not of type Integer");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new CreateSemaphoreStatement(var, expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        if(typeEnv.isDefined(var)){
            if(!typeEnv.lookup(var).equals(new model.type.Integer())){
                throw new MyException("Variable " + var + " is not of type Integer.");
            }
        } else {
            throw new MyException("Variable " + var + " is not defined.");
        }
        Type exprType = expression.typeCheck(typeEnv);
        if(!exprType.equals(new model.type.Integer())){
            throw new MyException("Expression is not of type Integer.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return "createSemaphore(" + var + ", " + expression.toString() + ")";
    }
}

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

public class NewBarrierStatement implements Statement{

    private final String var;
    private final Expression exp;

    public NewBarrierStatement(String var, Expression exp) {
        this.var = var;
        this.exp = exp;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Value number1 = exp.evaluate(state.symbolTable(), state.heap());
        if (!number1.getType().equals(new model.type.Integer())) {
            throw new MyException("NewBarrierStatement: Expression is not of IntType.");
        }
        int number = ((model.value.IntegerValue) number1).getValue();
        List<Integer> emptyList = new ArrayList<>();
        int newLocation = state.barrierTable().allocate(new Pair<>(number, emptyList));
        if (state.symbolTable().isDefined(var) && state.symbolTable().lookup(var).getType().equals(new model.type.Integer())) {
            state.symbolTable().update(var, new model.value.IntegerValue(newLocation));
        } else {
            throw new MyException("NewBarrierStatement: variable " + var + " is not defined or not of type Integer");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new NewBarrierStatement(var, exp.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        if (typeEnv.isDefined(var)) {
            if (!typeEnv.lookup(var).equals(new model.type.Integer())) {
                throw new MyException("Variable " + var + " is not of type Integer.");
            }
        } else {
            throw new MyException("Variable " + var + " is not defined.");
        }
        Type exprType = exp.typeCheck(typeEnv);
        if (!exprType.equals(new model.type.Integer())) {
            throw new MyException("Expression is not of type Integer.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return "newBarrier(" + var + ", " + exp.toString() + ")";
    }
}

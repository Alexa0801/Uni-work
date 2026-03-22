package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;
import model.value.Value;

public class NewLatchStatement implements Statement{

    private final String var;
    private final Expression exp;

    public NewLatchStatement(String var, Expression exp) {
        this.var = var;
        this.exp = exp;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Value numb1 = exp.evaluate(state.symbolTable(), state.heap());
        if (!numb1.getType().equals(new model.type.Integer())) {
            throw new MyException("NewLatch: expression is not an integer");
        }
        int number = ((model.value.IntegerValue)numb1).getValue();
        int nextFreeLocation = state.latchTable().allocate(number);
        if (!state.symbolTable().isDefined(var)) {
            throw new MyException("NewLatch: variable " + var + " is not defined");
        }
        if (!state.symbolTable().lookup(var).getType().equals(new model.type.Integer())) {
            throw new MyException("NewLatch: variable " + var + " is not of type integer");
        }
        state.symbolTable().update(var, new model.value.IntegerValue(nextFreeLocation));
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new NewLatchStatement(var, exp.deepCopy());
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
        Type exprType = exp.typeCheck(typeEnv);
        if(!exprType.equals(new model.type.Integer())){
            throw new MyException("Expression is not of type Integer.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return "newLatch(" + var + ", " + exp.toString() + ")";
    }
}

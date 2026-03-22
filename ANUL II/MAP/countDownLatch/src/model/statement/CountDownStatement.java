package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;
import model.value.IntegerValue;

public class CountDownStatement implements Statement{

    private final String var;

    public CountDownStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.symbolTable().isDefined(var))
            throw new MyException("Variable " + var + " is not defined.");
        if(!state.symbolTable().lookup(var).getType().equals(new model.type.Integer()))
            throw new MyException("Variable " + var + " is not of type Integer.");
        int foundIndex = ((model.value.IntegerValue) state.symbolTable().lookup(var)).getValue();
        if(!state.latchTable().containsKey(foundIndex))
            throw new MyException("Index " + foundIndex + " is not in the latch table.");
        int latchValue = state.latchTable().get(foundIndex);
        if(latchValue > 0) {
            state.latchTable().update(foundIndex, latchValue - 1);
        }
        state.out().add(new IntegerValue(state.getId()));
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new CountDownStatement(var);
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
        return typeEnv;
    }

    @Override
    public String toString() {
        return "countDown(" + var + ")";
    }
}

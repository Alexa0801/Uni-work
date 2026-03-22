package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;
import model.value.IntegerValue;

public class NewLockStatement implements Statement{
    private final String var;

    public NewLockStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        int newLockIndex = state.lockTable().addNewLockTableEntry(-1);
        if(state.symbolTable().isDefined(var)) {
            state.symbolTable().update(var, new IntegerValue(newLockIndex));
        } else {
            throw new MyException("Variable " + var + " is not defined.");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new NewLockStatement(var);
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
        return "newLock(" + var + ")";
    }
}

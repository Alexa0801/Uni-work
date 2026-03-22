package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

public class UnlockStatement implements Statement{

    private final String var;

    public UnlockStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(state.symbolTable().isDefined(var)) {
            int lockIndex = ((model.value.IntegerValue) state.symbolTable().lookup(var)).getValue();

                if (state.lockTable().isDefined(lockIndex)) {
                    int lockValue = state.lockTable().getLockTableValue(lockIndex);
                    if (lockValue == state.getId()) {
                        state.lockTable().updateLockTable(lockIndex, -1);
                    }
                } else {
                    throw new MyException("Lock index " + lockIndex + " is not defined in the lock table.");
                }

        } else {
            throw new MyException("Variable " + var + " is not defined.");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new UnlockStatement(var);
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
        return "unlock(" + var + ")";
    }
}

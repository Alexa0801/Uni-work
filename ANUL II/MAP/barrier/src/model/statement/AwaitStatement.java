package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

import java.util.List;

public class AwaitStatement implements Statement{

    private final String var;

    public AwaitStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.symbolTable().isDefined(var)){
            throw new MyException("Variable " + var + " is not defined.");
        }
        if(!state.symbolTable().lookup(var).getType().equals(new model.type.Integer())){
            throw new MyException("Variable " + var + " is not of type Integer.");
        }
        int foundIndex = ((model.value.IntegerValue) state.symbolTable().lookup(var)).getValue();
        if(!state.barrierTable().containsKey(foundIndex)){
            throw new MyException("Index " + foundIndex + " is not in the barrier table.");
        }
        var barrierEntry = state.barrierTable().get(foundIndex);
        int barrierValue = barrierEntry.getKey();
        List<Integer> barrierList = barrierEntry.getValue();
        int nl = barrierList.size();
        if(barrierValue > nl){
            if(!barrierList.contains(state.getId())){
                barrierList.add(state.getId());
            }
            state.executionStack().push(this);
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new AwaitStatement(var);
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
        return "await(" + var + ")";
    }
}

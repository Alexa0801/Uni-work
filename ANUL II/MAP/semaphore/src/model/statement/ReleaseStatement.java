package model.statement;

import javafx.util.Pair;
import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;
import model.value.Value;

import java.util.List;

public class ReleaseStatement implements Statement{

    private final String var;

    public ReleaseStatement(String var) {
        this.var = var;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(state.symbolTable().isDefined(var)){
            Value varValue = state.symbolTable().lookup(var);
            if(varValue.getType().equals(new model.type.Integer())){
                int foundIndex = ((model.value.IntegerValue) varValue).getValue();
                if(state.semaphoreTable().containsKey(foundIndex)){
                    Pair<Integer, List<Integer>> entry = state.semaphoreTable().get(foundIndex);
                    List<Integer> list1 = entry.getValue();
                    if(list1.contains(state.getId())){
                        list1.remove(Integer.valueOf(state.getId()));

                }
            }else {
                throw new MyException("ReleaseStatement: index " + foundIndex + " is not in the semaphore table.");
            }
        } else {
            throw new MyException("ReleaseStatement: variable " + var + " is not of type Integer.");
        }
        } else {
            throw new MyException("ReleaseStatement: variable " + var + " is not defined.");
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new ReleaseStatement(var);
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
        return "release(" + var + ")";
    }
}

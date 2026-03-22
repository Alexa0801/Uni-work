package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

public class SleepStatement implements Statement{

    private final int number;

    public SleepStatement(int number) {
        this.number = number;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if (number > 0) {
            Statement statement = new SleepStatement(number - 1);
            state.executionStack().push(statement);
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new SleepStatement(number);
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return typeEnv;
    }

    @Override
    public String toString() {
        return "sleep(" + number + ")";
    }
}

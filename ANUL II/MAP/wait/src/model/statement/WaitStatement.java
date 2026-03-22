package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.ConstantExpression;
import model.state.ProgramState;
import model.type.Type;
import model.value.IntegerValue;

public class WaitStatement implements Statement{
    private final int number;

    public WaitStatement(int number) {
        this.number = number;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(number != 0){
            Statement statement = new CompoundStatement(new PrintStatement(new ConstantExpression(new IntegerValue(number))), new WaitStatement(number - 1));
            state.executionStack().push(statement);
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new WaitStatement(number);
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return typeEnv;
    }

    @Override
    public String toString() {
        return "wait(" + number + ")";
    }
}

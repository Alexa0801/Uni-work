package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

public interface Statement {
    ProgramState execute(ProgramState state) throws MyException;
    Statement deepCopy() throws ADTException;
    MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException;
}

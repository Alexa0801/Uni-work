package repository;

import model.exceptions.MyException;
import model.state.ProgramState;
import model.statement.Statement;

import java.io.IOException;
import java.util.List;

public interface Repository {
    //ProgramState getCurrentProgram();
    void logProgramState(ProgramState programState) throws IOException, MyException;
    List<ProgramState> getProgramList();
    void setProgramList(List<ProgramState> newList);
    void addProgram(ProgramState program);
    void clear();
    List<Statement> allExamples();
}

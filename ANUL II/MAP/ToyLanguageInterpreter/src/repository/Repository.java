package repository;

import model.exceptions.MyException;
import model.state.ProgramState;

import java.io.IOException;
import java.util.List;

public interface Repository {
    //ProgramState getCurrentProgram();
    void logProgramState(ProgramState programState) throws IOException, MyException;
    List<ProgramState> getProgramList();
    void setProgramList(List<ProgramState> newList);
}

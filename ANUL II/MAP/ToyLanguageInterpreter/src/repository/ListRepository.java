package repository;

import model.exceptions.MyException;
import model.state.ProgramState;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ListRepository implements Repository {
    private List<ProgramState> programStateList;
    private final String logFilePath;

    public ListRepository(ProgramState programState, String logFilePath) {
        this.programStateList = new ArrayList<>();
        this.programStateList.add(programState);
        this.logFilePath = logFilePath;
    }

//    @Override
//    public ProgramState getCurrentProgram() {
//        return programStateList.get(0);
//    }

    @Override
    public void logProgramState(ProgramState programState) throws IOException, MyException {
        if (this.logFilePath != null) {
            PrintWriter logFile = null;
            try {
                logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
            } catch (IOException e) {
                throw new MyException("File writing error");
            }
            logFile.println(programState.toString());
            logFile.close();
        }
    }

    @Override
    public List<ProgramState> getProgramList() {
        return programStateList;
    }

    @Override
    public void setProgramList(List<ProgramState> newList) {
        this.programStateList = newList;
    }
}

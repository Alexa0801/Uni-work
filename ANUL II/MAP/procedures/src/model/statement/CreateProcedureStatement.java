package model.statement;

import javafx.util.Pair;
import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.ProgramState;
import model.type.Type;

import java.util.List;

public class CreateProcedureStatement implements Statement{

    private final String name;
    private final List<String> variables;
    private final Statement statement;

    public CreateProcedureStatement(String name, List<String> variables, Statement statement) {
        this.name = name;
        this.variables = variables;
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
            state.procedureTable().put(name, new Pair<>(variables, statement));
            return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new CreateProcedureStatement(name, variables, statement.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        return typeEnv;
    }

    @Override
    public String toString(){
        return name + "(" + variables.toString() + ") {\n" + statement.toString() + "\n}";
    }
}

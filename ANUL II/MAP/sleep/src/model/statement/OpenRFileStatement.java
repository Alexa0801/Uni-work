package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.FileAlreadyOpenException;
import model.exceptions.InvalidTypeException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public record OpenRFileStatement(Expression expression) implements Statement {

    @Override
    public ProgramState execute(ProgramState state) throws MyException {

        var value = expression.evaluate(state.symbolTable(), state.heap());
        if (!(value instanceof StringValue)) {
            throw new InvalidTypeException("Type must be String");
        }

        String fileName = ((StringValue) value).getValue();

        if (state.fileTable().isOpen(fileName)) {
            throw new FileAlreadyOpenException("File already open");
        }

        BufferedReader bufferReader;
        try {
            bufferReader = new BufferedReader(new FileReader(fileName));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        state.fileTable().addOpenFile(fileName, bufferReader);

        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new OpenRFileStatement(expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type typeExp = expression.typeCheck(typeEnv);
        if (typeExp.equals(new model.type.String())) {
            return typeEnv;
        } else {
            throw new MyException("OpenRFileStatement: Expression is not of StringType.");
        }
    }

    @Override
    public String toString() {
        return "OpenRFileStatement(" + expression.toString() + ')';
    }
}

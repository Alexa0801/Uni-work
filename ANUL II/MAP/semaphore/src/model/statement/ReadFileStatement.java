package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.FileNotOpenException;
import model.exceptions.InvalidTypeException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Integer;
import model.type.Type;
import model.value.IntegerValue;
import model.value.StringValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Objects;

public record ReadFileStatement(Expression expression, String varName) implements Statement {
    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        if(!state.symbolTable().isDefined(varName)||
                !Objects.equals(state.symbolTable().getType(varName), new Integer())) {
            throw new InvalidTypeException(varName);
        }

        var value = expression.evaluate(state.symbolTable(), state.heap());
        if(!(value instanceof StringValue)){
            throw new InvalidTypeException("Type must be String");
        }

        String fileName = ((StringValue) value).getValue();
        if(!state.fileTable().isOpen(fileName)){
            throw new FileNotOpenException(fileName);
        }
        BufferedReader br = state.fileTable().getOpenFile(fileName);
        String line;
        try {
            line = br.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if(line == null){
            state.symbolTable().update(varName,new IntegerValue(0));
        }
        else{
            state.symbolTable().update(varName,new IntegerValue(java.lang.Integer.parseInt(line)));
        }
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new ReadFileStatement(expression.deepCopy(), varName);
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type typeExp = expression.typeCheck(typeEnv);
        Type typeVar = typeEnv.lookup(varName);
        if (!typeExp.equals(new model.type.String())) {
            throw new MyException("ReadFileStatement: Expression is not of StringType.");
        }
        if (!typeVar.equals(new Integer())) {
            throw new MyException("ReadFileStatement: Variable is not of IntegerType.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return "ReadFileStatement(" + expression.toString() + ", " + varName + ')';
    }
}

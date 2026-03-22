package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.expression.NotExpression;
import model.state.ProgramState;
import model.type.Type;

public class RepeatUntilStatement implements Statement {
    private final Statement statement;
    private final Expression expression;

    public RepeatUntilStatement(Statement statement, Expression expression) {
        this.statement = statement;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        WhileStatement whileStmt = new WhileStatement(new NotExpression(expression), statement);
        state.executionStack().push(new CompoundStatement(statement, whileStmt));
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new RepeatUntilStatement(statement.deepCopy(), expression.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        statement.typeCheck(typeEnv.deepCopy());
        Type exprType = expression.typeCheck(typeEnv);
        if (!exprType.equals(new model.type.Boolean())) {
            throw new MyException("Repeat-Until: condition is not a boolean.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return "repeat {" + statement + "} until (" + expression + ")";
    }
}

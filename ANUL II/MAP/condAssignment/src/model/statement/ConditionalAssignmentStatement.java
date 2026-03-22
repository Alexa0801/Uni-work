package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;

public class ConditionalAssignmentStatement implements Statement{
    private final String variableName;
    private final Expression expression1;
    private final Expression expression2;
    private final Expression expression3;

    public ConditionalAssignmentStatement(String variableName, Expression expression1, Expression expression2, Expression expression3) {
        this.variableName = variableName;
        this.expression1 = expression1;
        this.expression2 = expression2;
        this.expression3 = expression3;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Statement ifStmt = new IfStatement(
                expression1,
                new AssignmentStatement(expression2, variableName),
                new AssignmentStatement(expression3, variableName)
        );
        state.executionStack().push(ifStmt);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new ConditionalAssignmentStatement(variableName, expression1.deepCopy(), expression2.deepCopy(), expression3.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type varType = typeEnv.lookup(variableName);
        Type expr1Type = expression1.typeCheck(typeEnv);
        Type expr2Type = expression2.typeCheck(typeEnv);
        Type expr3Type = expression3.typeCheck(typeEnv);

        if (!expr1Type.equals(new model.type.Boolean())) {
            throw new MyException("Conditional Assignment: first expression is not a boolean.");
        }
        if (!expr2Type.equals(varType)) {
            throw new MyException("Conditional Assignment: second expression type does not match variable type.");
        }
        if (!expr3Type.equals(varType)) {
            throw new MyException("Conditional Assignment: third expression type does not match variable type.");
        }
        return typeEnv;
    }

    @Override
    public String toString() {
        return variableName + " = " + expression1 + " ? " + expression2 + " : " + expression3;
    }
}

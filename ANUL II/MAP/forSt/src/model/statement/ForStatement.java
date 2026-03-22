package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.BinaryOperatorExpression;
import model.expression.Expression;
import model.expression.VariableExpression;
import model.state.ProgramState;
import model.type.Type;

public class ForStatement implements Statement{
    private final String variableName;
    private final Expression expression1;
    private final Expression expression2;
    private final Expression expression3;
    private final Statement statement;

    public ForStatement(String variableName, Expression expression1, Expression expression2, Expression expression3, Statement statement) {
        this.variableName = variableName;
        this.expression1 = expression1;
        this.expression2 = expression2;
        this.expression3 = expression3;
        this.statement = statement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Statement statement = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                new CompoundStatement(
                        new AssignmentStatement(expression1, "v"),
                        new WhileStatement(
                                new BinaryOperatorExpression("<", new VariableExpression("v"), expression2),
                                new CompoundStatement(
                                        this.statement,
                                        new AssignmentStatement(new BinaryOperatorExpression("+", new VariableExpression("v"), expression3), "v")
                                )
                        )
                )
        );
        state.executionStack().push(statement);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new ForStatement(variableName, expression1.deepCopy(), expression2.deepCopy(), expression3.deepCopy(), statement.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        typeEnv.add(variableName, new model.type.Integer());
        Type expr1 = expression1.typeCheck(typeEnv);
        Type expr2 = expression2.typeCheck(typeEnv);
        Type expr3 = expression3.typeCheck(typeEnv);
        if(!expr1.equals(new model.type.Integer()))
            throw new MyException("For: first expression is not an integer.");
        if(!expr2.equals(new model.type.Integer()))
            throw new MyException("For: second expression is not an integer.");
        if(!expr3.equals(new model.type.Integer()))
            throw new MyException("For: third expression is not an integer.");
        return typeEnv;
    }

    @Override
    public String toString() {
        return "for(" + variableName + " = " + expression1 + "; " + variableName + " < " + expression2 + "; " +
                variableName + " = " + variableName + " + " + expression3 + ") { " + statement + " }";
    }
}

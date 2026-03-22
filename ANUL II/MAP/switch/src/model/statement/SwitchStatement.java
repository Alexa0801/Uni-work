package model.statement;

import model.adts.MyIDict;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.expression.BinaryOperatorExpression;
import model.expression.Expression;
import model.state.ProgramState;
import model.type.Type;

public class SwitchStatement implements Statement{

    private final Expression expression;
    private final Expression case1;
    private final Expression case2;
    private final Statement statement1;
    private final Statement statement2;
    private final Statement defaultStatement;

    public SwitchStatement(Expression expression, Expression case1, Expression case2, Statement statement1, Statement statement2, Statement defaultStatement) {
        this.expression = expression;
        this.case1 = case1;
        this.case2 = case2;
        this.statement1 = statement1;
        this.statement2 = statement2;
        this.defaultStatement = defaultStatement;
    }

    @Override
    public ProgramState execute(ProgramState state) throws MyException {
        Statement statement = new IfStatement(
                new BinaryOperatorExpression("==", expression, case1),
                statement1,
                new IfStatement(
                        new BinaryOperatorExpression("==", expression, case2),
                        statement2,
                        defaultStatement
                )
        );
        state.executionStack().push(statement);
        return null;
    }

    @Override
    public Statement deepCopy() throws ADTException {
        return new SwitchStatement(expression.deepCopy(), case1.deepCopy(), case2.deepCopy(), statement1.deepCopy(), statement2.deepCopy(), defaultStatement.deepCopy());
    }

    @Override
    public MyIDict<String, Type> typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type exprType = expression.typeCheck(typeEnv);
        Type case1Type = case1.typeCheck(typeEnv);
        Type case2Type = case2.typeCheck(typeEnv);

        if (!case1Type.equals(exprType)) {
            throw new MyException("Switch: case1 type does not match expression type.");
        }
        if (!case2Type.equals(exprType)) {
            throw new MyException("Switch: case2 type does not match expression type.");
        }

        statement1.typeCheck(typeEnv.deepCopy());
        statement2.typeCheck(typeEnv.deepCopy());
        defaultStatement.typeCheck(typeEnv.deepCopy());

        return typeEnv;
    }

    @Override
    public String toString() {
        return "(switch " + expression + "\n(case " + case1 + ": " + statement1 + ")" + "\n(case " + case2 + ": " + statement2 + ")" + "\n(default: " + defaultStatement + "))";
    }
}

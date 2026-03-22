package model.expression;

import model.adts.MyIDict;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Type;
import model.value.Value;

public class MulExpression implements Expression {

    private final Expression expr1;
    private final Expression expr2;

    public MulExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) throws MyException {
        return new BinaryOperatorExpression("-",
                new BinaryOperatorExpression("*", expr1, expr2),
                new BinaryOperatorExpression("+", expr1, expr2)).evaluate(symTable, heap);
    }

    @Override
    public String toString() {
        return "MUL(" + expr1.toString() + ", " + expr2.toString() + ")";
    }

    @Override
    public Expression deepCopy() {
        return new MulExpression(expr1.deepCopy(), expr2.deepCopy());
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type res1 = expr1.typeCheck(typeEnv);
        Type res2 = expr2.typeCheck(typeEnv);
        if (res1.equals(res2)) {
            return res1;
        } else {
            throw new MyException("Multiplication operands have different types: " + res1 + " and " + res2);
        }
    }
}

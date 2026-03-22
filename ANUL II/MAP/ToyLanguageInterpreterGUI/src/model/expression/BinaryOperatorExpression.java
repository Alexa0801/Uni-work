package model.expression;

import model.adts.MyIDict;
import model.exceptions.EvaluationException;
import model.exceptions.MyException;
import model.state.Heap;
import model.state.SymbolTable;
import model.type.Boolean;
import model.type.Integer;
import model.type.Type;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.Value;

public record BinaryOperatorExpression
        (String operator, Expression left, Expression right)
        implements Expression {

    @Override
    public Value evaluate(SymbolTable symTable, Heap heap) throws MyException {
        var leftTerm = left.evaluate(symTable, heap);
        var rightTerm = right.evaluate(symTable, heap);

        switch (operator) {
            case "+", "-", "*", "/":
                checkTypes(leftTerm, rightTerm, new Integer());
                var leftValue = (IntegerValue) leftTerm;
                var rightValue = (IntegerValue) rightTerm;
                return evaluateArithmeticExpression(leftValue, rightValue);
            case "&&", "||":
                checkTypes(leftTerm, rightTerm, new Boolean());
                var leftValueB = (BooleanValue) leftTerm;
                var rightValueB = (BooleanValue) rightTerm;
                return evaluateBooleanExpression(leftValueB, rightValueB);
            case "<", "<=", "==", "!=", ">", ">=":
                checkTypes(leftTerm, rightTerm, new Integer());
                var leftValueR = (IntegerValue) leftTerm;
                var rightValueR = (IntegerValue) rightTerm;
                return evaluateRelationalExpression(leftValueR, rightValueR);
        }

        throw new EvaluationException("Unknown operator" + operator);
    }

    private void checkTypes(Value leftTerm, Value rightTerm, Type type) throws EvaluationException {
        if (!leftTerm.getType().equals(type) ||
                !rightTerm.getType().equals(type)) {
            throw new EvaluationException("Wrong types for operator " + operator);
        }
    }

    private IntegerValue evaluateArithmeticExpression(IntegerValue leftValue, IntegerValue rightValue) throws MyException {
        switch (operator) {
            case "+":
                return new IntegerValue(leftValue.getValue() + rightValue.getValue());
            case "-":
                return new IntegerValue(leftValue.getValue() - rightValue.getValue());
            case "*":
                return new IntegerValue(leftValue.getValue() * rightValue.getValue());
            case "/":
                if(rightValue.getValue() == 0)
                    throw new MyException("Division by 0");
                return new IntegerValue(leftValue.getValue() / rightValue.getValue());
            default:
                throw new MyException("Unreachable code");
        }
    }

    private BooleanValue evaluateBooleanExpression(BooleanValue leftValue, BooleanValue rightValue) throws MyException {
        return switch (operator) {
            case "&&" -> new BooleanValue(leftValue.getValue() && rightValue.getValue());
            case "||" -> new BooleanValue(leftValue.getValue() || rightValue.getValue());
            default -> throw new MyException("Unreachable code");
        };
    }

    private BooleanValue evaluateRelationalExpression(IntegerValue leftValue, IntegerValue rightValue) throws MyException {
        return switch (operator) {
            case "<" -> new BooleanValue(leftValue.getValue() < rightValue.getValue());
            case "<=" -> new BooleanValue(leftValue.getValue() <= rightValue.getValue());
            case "==" -> new BooleanValue(leftValue.getValue() == rightValue.getValue());
            case "!=" -> new BooleanValue(leftValue.getValue() != rightValue.getValue());
            case ">" -> new BooleanValue(leftValue.getValue() > rightValue.getValue());
            case ">=" -> new BooleanValue(leftValue.getValue() >= rightValue.getValue());
            default -> throw new MyException("Unreachable code");
        };
    }

    @Override
    public String toString(){
        return "(" + left.toString()+operator+right.toString()+")";
    }

    @Override
    public Expression deepCopy() {
        return new BinaryOperatorExpression(operator, left.deepCopy(), right.deepCopy());
    }

    @Override
    public Type typeCheck(MyIDict<String, Type> typeEnv) throws MyException {
        Type leftType = left.typeCheck(typeEnv);
        Type rightType = right.typeCheck(typeEnv);

        switch (operator) {
            case "+", "-", "*", "/":
                if (leftType.equals(new Integer())){
                    if (rightType.equals(new Integer())) {
                        return new Integer();
                    } else {
                        throw new MyException("Right operand is not an integer");
                    }
                } else {
                    throw new MyException("Left operand is not an integer");
                }

            case "&&", "||":
                if (leftType.equals(new Boolean())){
                    if(rightType.equals(new Boolean())){
                        return new Boolean();
                    } else {
                        throw new MyException("Right operand is not a boolean");
                    }
                } else {
                    throw new MyException("Left operand is not a boolean");
                }
            case "<", "<=", "==", "!=", ">", ">=":
                if (leftType.equals(new Integer())){
                    if (rightType.equals(new Integer())) {
                        return new Boolean();
                    } else {
                        throw new MyException("Right operand is not an integer");
                    }
                } else {
                    throw new MyException("Left operand is not an integer");
                }
            default:
                throw new MyException("Unknown operator " + operator);
        }
    }
}

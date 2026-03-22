import controller.Controller;
import model.exceptions.MyException;
import model.expression.BinaryOperatorExpression;
import model.expression.ConstantExpression;
import model.expression.VariableExpression;
import model.state.*;
import model.statement.*;
import model.type.Boolean;
import model.type.Integer;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.StringValue;
import repository.ListRepository;
import repository.Repository;

import java.util.Scanner;

public class Main {
    public static Statement example1() {
        return new CompoundStatement(new VariableDeclarationStatement(new Integer(), "v"),
                new CompoundStatement(new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                        new PrintStatement(new VariableExpression("v"))));
    }

//    int a;int b; a=2+3*5;b=a+1;Print(b) is represented as:
//    IStmt ex2 = new CompStmt( new VarDeclStmt("a",new IntType()),
//            new CompStmt(new VarDeclStmt("b",new IntType()),
//                    new CompStmt(new AssignStmt("a", new ArithExp('+',new ValueExp(new IntValue(2)),new ArithExp('*',new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
//                            new CompStmt(new AssignStmt("b",new ArithExp('+',new VarExp("a"), new ValueExp(new IntValue(1)))), new PrintStmt(new VarExp("b")))))

    public static Statement example2() {
        return new CompoundStatement(new VariableDeclarationStatement(new Integer(), "a"),
                new CompoundStatement(new VariableDeclarationStatement(new Integer(), "b"),
                        new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new ConstantExpression(new IntegerValue(2)),
                                new BinaryOperatorExpression("*", new ConstantExpression(new IntegerValue(3)),
                                        new ConstantExpression(new IntegerValue(5)))), "a"),
                                new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new VariableExpression("a"), new ConstantExpression(new IntegerValue(1))), "b"), new PrintStatement(new VariableExpression("b"))))));

    }

    //    bool a; int v; a=true;(If a Then v=2 Else v=3);Print(v) is represented as
//    Stmt ex3 = new CompStmt(new VarDeclStmt("a",new BoolType()),
//            new CompStmt(new VarDeclStmt("v", new IntType()),
//                    new CompStmt(new AssignStmt("a", new ValueExp(new BoolValue(true))),
//                            new CompStmt(new IfStmt(new VarExp("a"),new AssignStmt("v",new ValueExp(new IntValue(2))),
//                            new AssignStmt("v", new ValueExp(new IntValue(3)))), new PrintStmt(new VarExp("v")))))))
//
    public static Statement example3() {
        return new CompoundStatement(new VariableDeclarationStatement(new Boolean(), "a"),
                new CompoundStatement(new VariableDeclarationStatement(new Integer(), "v"),
                        new CompoundStatement(new AssignmentStatement(new ConstantExpression(new BooleanValue(true)), "a"),
                                new CompoundStatement(new IfStatement(new VariableExpression("a"), new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                                        new AssignmentStatement(new ConstantExpression(new IntegerValue(3)), "v")), new PrintStatement(new VariableExpression("v"))))));
    }

    public static Statement example4() {
        ConstantExpression fileNameExpression = new ConstantExpression(new StringValue("test.in"));
        Statement program = new CompoundStatement(
                new VariableDeclarationStatement(new model.type.String(), "varf"), new CompoundStatement(
                new AssignmentStatement(fileNameExpression, "varf"), new CompoundStatement(
                new OpenRFileStatement(new VariableExpression("varf")), new CompoundStatement(
                new VariableDeclarationStatement(new Integer(), "varc"), new CompoundStatement(
                new ReadFileStatement(new VariableExpression("varf"), "varc"), new CompoundStatement(
                new PrintStatement(new VariableExpression("varc")), new CompoundStatement(
                new ReadFileStatement(new VariableExpression("varf"), "varc"), new CompoundStatement(
                new PrintStatement(new VariableExpression("varc")),
                new CloseRFileStatement(new VariableExpression("varf"))
        ))))))));
        return program;
    }
    public static void main(String[] args) throws MyException {
        Scanner scanner1 = new Scanner(System.in);
        System.out.print("Enter log file name: ");
        String fileName = scanner1.nextLine();
        while (true) {
            try {
                System.out.println("Choose example");
                System.out.println("0. Exit");
                System.out.println("1. example 1: int v; v=2; print(v)");
                System.out.println("2. example 2: int a; int b; a=2+3*5; b=a+1; print(b)");
                System.out.println("3. example 3: bool a; int v; a=true; if a then v=2 else v=3; print(v)");
                System.out.println("4. example 4: file operations");

                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter your choice(1, 2, 3): ");

                int choice = scanner.nextInt();
                if (choice == 0) {
                    System.out.println("Exiting...");
                    break;
                }

                Statement example;
                switch (choice) {
                    case 1:
                        example = example1();
                        break;
                    case 2:
                        example = example2();
                        break;
                    case 3:
                        example = example3();
                        break;
                    case 4:
                        example = example4();
                        break;
                    default:
                        System.out.println("Invalid choice, using example 1");
                        example = example1();
                }

                ExecutionStack stk = new StackExecutionStack();
                SymbolTable sym = new MapSymbolTable();
                Out out = new ListOut();
                FileTable fileTable = new MapFileTable();
                Heap heap = new MapHeap();

                ProgramState prg = new ProgramState(stk, sym, out, fileTable, heap, 1);
                prg.executionStack().push(example);
                Repository repo = new ListRepository(prg, fileName);
                Controller controller = new Controller(repo);
                controller.setDisplayFlag(true);
                controller.allSteps();
            } catch (Exception ex) {
                System.out.println("Error " + ex.getMessage());
            }


        }
    }
}

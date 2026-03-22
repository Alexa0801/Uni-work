package repository;

import model.exceptions.MyException;
import model.expression.BinaryOperatorExpression;
import model.expression.ConstantExpression;
import model.expression.ReadHeapExpression;
import model.expression.VariableExpression;
import model.state.*;
import model.statement.*;
import model.type.Reference;
import model.value.BooleanValue;
import model.value.IntegerValue;
import model.value.StringValue;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ListRepository implements Repository {
    private List<ProgramState> programStateList;
    private final String logFilePath;

    public ListRepository(String logFilePath) {
        this.programStateList = new ArrayList<>();
        this.logFilePath = logFilePath;
    }

    public ListRepository(ProgramState programState, String logFilePath) {
        this.programStateList = new ArrayList<>();
        this.programStateList.add(programState);
        this.logFilePath = logFilePath;
    }

    @Override
    public void addProgram(ProgramState program) {
        this.programStateList.add(program);
    }

    @Override
    public void logProgramState(ProgramState programState) throws IOException, MyException {
        if (this.logFilePath != null) {
            PrintWriter logFile = null;
            try {
                logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
            } catch (IOException e) {
                throw new MyException("File writing error");
            }
            logFile.println(programState.toString());
            logFile.close();
        }
    }

    @Override
    public List<ProgramState> getProgramList() {
        return programStateList;
    }

    @Override
    public void setProgramList(List<ProgramState> newList) {
        this.programStateList = newList;
    }

    @Override
    public List<Statement> allExamples() {
        List<Statement> examples = new ArrayList<>();
        Statement example1 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                new CompoundStatement(new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                        new PrintStatement(new VariableExpression("v"))));

        Statement example2 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "a"),
                new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "b"),
                        new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new ConstantExpression(new IntegerValue(2)),
                                new BinaryOperatorExpression("*", new ConstantExpression(new IntegerValue(3)),
                                        new ConstantExpression(new IntegerValue(5)))), "a"),
                                new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new VariableExpression("a"), new ConstantExpression(new IntegerValue(1))), "b"), new PrintStatement(new VariableExpression("b"))))));

        Statement example3 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Boolean(), "a"),
                new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                        new CompoundStatement(new AssignmentStatement(new ConstantExpression(new BooleanValue(true)), "a"),
                                new CompoundStatement(new IfStatement(new VariableExpression("a"), new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                                        new AssignmentStatement(new ConstantExpression(new IntegerValue(3)), "v")), new PrintStatement(new VariableExpression("v"))))));

        ConstantExpression fileNameExpression = new ConstantExpression(new StringValue("test.in"));
        Statement example4 = new CompoundStatement(
                new VariableDeclarationStatement(new model.type.String(), "varf"), new CompoundStatement(
                new AssignmentStatement(fileNameExpression, "varf"), new CompoundStatement(
                new OpenRFileStatement(new VariableExpression("varf")), new CompoundStatement(
                new VariableDeclarationStatement(new model.type.Integer(), "varc"), new CompoundStatement(
                new ReadFileStatement(new VariableExpression("varf"), "varc"), new CompoundStatement(
                new PrintStatement(new VariableExpression("varc")), new CompoundStatement(
                new ReadFileStatement(new VariableExpression("varf"), "varc"), new CompoundStatement(
                new PrintStatement(new VariableExpression("varc")),
                new CloseRFileStatement(new VariableExpression("varf"))
        ))))))));

    //Ref int v;new(v,20);Ref Ref int a; new(a,v);print(v);print(a)
        Statement example5 = new CompoundStatement(
                new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new Reference(new Reference(new model.type.Integer())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new PrintStatement(new VariableExpression("a"))
                                        )
                                )
                        )
                )
        );

    //Ref int v;new(v,20);Ref Ref int a; new(a,v);print(rH(v));print(rH(rH(a))+5)
        Statement example6 = new CompoundStatement(
                new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new Reference(new Reference(new model.type.Integer())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new PrintStatement(
                                                        new ReadHeapExpression(
                                                                new VariableExpression("v")
                                                        )
                                                ),
                                                new PrintStatement(
                                                        new BinaryOperatorExpression("+",
                                                                new ReadHeapExpression(
                                                                        new ReadHeapExpression(
                                                                                new VariableExpression("a")
                                                                        )
                                                                ),
                                                                new ConstantExpression(new IntegerValue(5))
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );

    //Ref int v;new(v,20);print(rH(v)); wH(v,30);print(rH(v)+5);
        Statement example7 = new CompoundStatement(
                new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new PrintStatement(
                                        new ReadHeapExpression(
                                                new VariableExpression("v")
                                        )
                                ),
                                new CompoundStatement(
                                        new WriteHeapStatement("v", new ConstantExpression(new IntegerValue(30))),
                                        new PrintStatement(
                                                new BinaryOperatorExpression("+",
                                                        new ReadHeapExpression(
                                                                new VariableExpression("v")
                                                        ),
                                                        new ConstantExpression(new IntegerValue(5))
                                                )
                                        )
                                )
                        )
                )
        );

    //Ref int v;new(v,20);Ref Ref int a; new(a,v); new(v,30);print(rH(rH(a)))
                Statement example8 = new CompoundStatement(new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v"),
                new CompoundStatement(new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(new VariableDeclarationStatement(new Reference(new Reference(new model.type.Integer())), "a"),
                                new CompoundStatement(new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(new NewStatement("v", new ConstantExpression(new IntegerValue(30))),
                                                new PrintStatement(
                                                        new model.expression.ReadHeapExpression(
                                                                new model.expression.ReadHeapExpression(
                                                                        new VariableExpression("a")
                                                                )
                                                        )
                                                ))))));
     //int v; v=4; (while (v>0) print(v);v=v-1);print(v)
        Statement example9 = new CompoundStatement(
                new VariableDeclarationStatement(new model.type.Integer(), "v"),
                new CompoundStatement(
                        new AssignmentStatement(new ConstantExpression(new IntegerValue(4)), "v"),
                        new CompoundStatement(
                                new WhileStatement(
                                        new BinaryOperatorExpression(">", new VariableExpression("v"), new ConstantExpression(new IntegerValue(0))),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new AssignmentStatement(new BinaryOperatorExpression("-", new VariableExpression("v"), new ConstantExpression(new IntegerValue(1))),
                                                        "v"))),
                                new PrintStatement(new VariableExpression("v")))));
    //int v; Ref int a; v=10;new(a,22);
    //fork(wH(a,30);
    // v=32;
    // print(v);
    // print(rH(a)));
    //print(v);
    // print(rH(a))
        Statement example10 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                new CompoundStatement(new VariableDeclarationStatement(new Reference(new model.type.Integer()), "a"),
                        new CompoundStatement(new AssignmentStatement(new ConstantExpression(new IntegerValue(10)), "v"),
                                new CompoundStatement(new NewStatement("a", new ConstantExpression(new IntegerValue(22))),
                                        new CompoundStatement(new ForkStatement(
                                                new CompoundStatement(new WriteHeapStatement("a", new ConstantExpression(new IntegerValue(30))),
                                                        new CompoundStatement(new AssignmentStatement(new ConstantExpression(new IntegerValue(32)), "v"),
                                                                new CompoundStatement(new PrintStatement(new VariableExpression("v")),
                                                                        new PrintStatement(new ReadHeapExpression(new VariableExpression("a"))))))
                                        ), new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")), new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                        ))))));


        Statement lockExample = new CompoundStatement(
                new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v1"),
                new CompoundStatement(
                        new VariableDeclarationStatement(new Reference(new model.type.Integer()), "v2"),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new model.type.Integer(), "x"),
                                new CompoundStatement(
                                        new VariableDeclarationStatement(new model.type.Integer(), "q"),
                                        new CompoundStatement(
                                                new NewStatement("v1", new ConstantExpression(new IntegerValue(20))),
                                                new CompoundStatement(
                                                        new NewStatement("v2", new ConstantExpression(new IntegerValue(30))),
                                                        new CompoundStatement(
                                                                new NewLockStatement("x"),
                                                                new CompoundStatement(
                                                                        new ForkStatement(
                                                                                new CompoundStatement(
                                                                                        new ForkStatement(
                                                                                                new CompoundStatement(
                                                                                                        new LockStatement("x"),
                                                                                                        new CompoundStatement(
                                                                                                                new WriteHeapStatement("v1", new BinaryOperatorExpression("-",
                                                                                                                        new ReadHeapExpression(new VariableExpression("v1")),
                                                                                                                        new ConstantExpression(new IntegerValue(1))
                                                                                                                )),
                                                                                                                new UnlockStatement("x")
                                                                                                        )
                                                                                                )
                                                                                        ), new CompoundStatement(
                                                                                                new LockStatement("x"),
                                                                                                new CompoundStatement(
                                                                                                        new WriteHeapStatement("v1", new BinaryOperatorExpression("*",
                                                                                                                new ReadHeapExpression(new VariableExpression("v1")),
                                                                                                                new ConstantExpression(new IntegerValue(10))
                                                                                                        )),
                                                                                                        new UnlockStatement("x")
                                                                                                )
                                                                                )
                                                                                )
                                                                        ), new CompoundStatement(
                                                                                new NewLockStatement("q"),
                                                                                new CompoundStatement(
                                                                                        new ForkStatement(
                                                                                                new CompoundStatement(
                                                                                                        new ForkStatement(
                                                                                                                new CompoundStatement(
                                                                                                                        new LockStatement("q"),
                                                                                                                        new CompoundStatement(
                                                                                                                                new WriteHeapStatement("v2", new BinaryOperatorExpression("+",
                                                                                                                                        new ReadHeapExpression(new VariableExpression("v2")),
                                                                                                                                        new ConstantExpression(new IntegerValue(5))
                                                                                                                                )),
                                                                                                                                new UnlockStatement("q")
                                                                                                                        )
                                                                                                                )
                                                                                                        ), new CompoundStatement(
                                                                                                                new LockStatement("q"),
                                                                                                                new CompoundStatement(
                                                                                                                        new WriteHeapStatement("v2", new BinaryOperatorExpression("*",
                                                                                                                                new ReadHeapExpression(new VariableExpression("v2")),
                                                                                                                                new ConstantExpression(new IntegerValue(10))
                                                                                                                        )),
                                                                                                                        new UnlockStatement("q")
                                                                                                )
                                                                                                )
                                                                                        )
                                                                                ), new CompoundStatement(
                                                                                        new LockStatement("x"),
                                                                                        new CompoundStatement(
                                                                                                new PrintStatement(new ReadHeapExpression(new VariableExpression("v1"))),
                                                                                                new CompoundStatement(
                                                                                                        new UnlockStatement("x"),
                                                                                                        new CompoundStatement(
                                                                                                                new LockStatement("q"),
                                                                                                                new CompoundStatement(
                                                                                                                        new PrintStatement(new ReadHeapExpression(new VariableExpression("v2"))),
                                                                                                                        new UnlockStatement("q")
                                                                                                )
                                                                                        )
                                                                                )
                                                                )
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        ))));

        examples.add(example1);
        examples.add(example2);
        examples.add(example3);
        examples.add(example4);
        examples.add(example5);
        examples.add(example6);
        examples.add(example7);
        examples.add(example8);
        examples.add(example9);
        examples.add(example10);
        examples.add(lockExample);

        return examples;
    }

    @Override
    public void clear() {
        this.programStateList.clear();
    }

}

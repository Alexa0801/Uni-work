import controller.Controller;
import model.adts.MyDict;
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
import repository.ListRepository;
import repository.Repository;
import view.TextMenu;
import view.commands.ExitCommand;
import view.commands.RunExampleCommand;

import javax.swing.plaf.nimbus.State;

public class Interpreter {
    public static void main(String[] args) {
        try {
            TextMenu menu = new TextMenu();
            try {
                Statement example1 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                        new CompoundStatement(new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                                new PrintStatement(new VariableExpression("v"))));
                example1.typeCheck(new MyDict<>());
                ExecutionStack stack1 = new StackExecutionStack();
                SymbolTable symTable1 = new MapSymbolTable();
                Out out1 = new ListOut();
                FileTable fileTable1 = new MapFileTable();
                Heap heap1 = new MapHeap();
                ProgramState program1 = new ProgramState(stack1, symTable1, out1, fileTable1, heap1, 1);
                stack1.push(example1);
                Repository repo1 = new ListRepository(program1, "log1.txt");
                Controller ctrl1 = new Controller(repo1);
                menu.addCommand(new RunExampleCommand("1", "example 1", ctrl1));
            } catch (Exception e) {
                menu.addCommand(new RunExampleCommand("1", "Error example 1 " + e.getMessage(), null));
            }

            try {
                Statement example2 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "a"),
                        new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "b"),
                                new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new ConstantExpression(new IntegerValue(2)),
                                        new BinaryOperatorExpression("*", new ConstantExpression(new IntegerValue(3)),
                                                new ConstantExpression(new IntegerValue(5)))), "a"),
                                        new CompoundStatement(new AssignmentStatement(new BinaryOperatorExpression("+", new VariableExpression("a"), new ConstantExpression(new IntegerValue(1))), "b"), new PrintStatement(new VariableExpression("b"))))));
                example2.typeCheck(new MyDict<>());
                ExecutionStack stack2 = new StackExecutionStack();
                SymbolTable symTable2 = new MapSymbolTable();
                Out out2 = new ListOut();
                FileTable fileTable2 = new MapFileTable();
                Heap heap2 = new MapHeap();
                ProgramState program2 = new ProgramState(stack2, symTable2, out2, fileTable2, heap2, 1);
                stack2.push(example2);
                Repository repo2 = new ListRepository(program2, "log2.txt");
                Controller ctrl2 = new Controller(repo2);
                menu.addCommand(new RunExampleCommand("2", "example 2", ctrl2));
            } catch (Exception e) {
                menu.addCommand(new RunExampleCommand("2", "Error example 2 " + e.getMessage(), null));
            }

            try {
                Statement example3 = new CompoundStatement(new VariableDeclarationStatement(new model.type.Boolean(), "a"),
                        new CompoundStatement(new VariableDeclarationStatement(new model.type.Integer(), "v"),
                                new CompoundStatement(new AssignmentStatement(new ConstantExpression(new BooleanValue(true)), "a"),
                                        new CompoundStatement(new IfStatement(new VariableExpression("a"), new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                                                new AssignmentStatement(new ConstantExpression(new IntegerValue(3)), "v")), new PrintStatement(new VariableExpression("v"))))));
                example3.typeCheck(new MyDict<>());
                ExecutionStack stack3 = new StackExecutionStack();
                SymbolTable symTable3 = new MapSymbolTable();
                Out out3 = new ListOut();
                FileTable fileTable3 = new MapFileTable();
                Heap heap3 = new MapHeap();
                ProgramState program3 = new ProgramState(stack3, symTable3, out3, fileTable3, heap3, 1);
                stack3.push(example3);
                Repository repo3 = new ListRepository(program3, "log3.txt");
                Controller ctrl3 = new Controller(repo3);
                menu.addCommand(new RunExampleCommand("3", "example 3", ctrl3));
            } catch (Exception e) {
                menu.addCommand(new RunExampleCommand("3", "Error example 3 " + e.getMessage(), null));
            }

            try {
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
                example4.typeCheck(new MyDict<>());
                ExecutionStack stack4 = new StackExecutionStack();
                SymbolTable symTable4 = new MapSymbolTable();
                Out out4 = new ListOut();
                FileTable fileTable4 = new MapFileTable();
                Heap heap4 = new MapHeap();
                ProgramState program4 = new ProgramState(stack4, symTable4, out4, fileTable4, heap4, 1);
                stack4.push(example4);
                Repository repo4 = new ListRepository(program4, "log4.txt");
                Controller ctrl4 = new Controller(repo4);
                menu.addCommand(new RunExampleCommand("4", "example 4", ctrl4));
            } catch (Exception e) {
                menu.addCommand(new RunExampleCommand("4", "Error example 4 " + e.getMessage(), null));
            }

            //Ref int v;new(v,20);Ref Ref int a; new(a,v);print(v);print(a)
            try{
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
                example5.typeCheck(new MyDict<>());
                ExecutionStack stack5 = new StackExecutionStack();
                SymbolTable symTable5 = new MapSymbolTable();
                Out out5 = new ListOut();
                FileTable fileTable5 = new MapFileTable();
                Heap heap5 = new MapHeap();
                ProgramState program5 = new ProgramState(stack5, symTable5, out5, fileTable5, heap5, 1);
                stack5.push(example5);
                Repository repo5 = new ListRepository(program5, "log5.txt");
                Controller ctrl5 = new Controller(repo5);
                menu.addCommand(new RunExampleCommand("5", "example 5", ctrl5));
            }catch (Exception e){
                menu.addCommand(new RunExampleCommand("5", "Error example 5 " + e.getMessage(), null));
            }

            //Ref int v;new(v,20);Ref Ref int a; new(a,v);print(rH(v));print(rH(rH(a))+5)
            try {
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

                example6.typeCheck(new MyDict<>());
                ExecutionStack stack6 = new StackExecutionStack();
                SymbolTable symTable6 = new MapSymbolTable();
                Out out6 = new ListOut();
                FileTable fileTable6 = new MapFileTable();
                Heap heap6 = new MapHeap();
                ProgramState program6 = new ProgramState(stack6, symTable6, out6, fileTable6, heap6 ,1);
                stack6.push(example6);
                Repository repo6 = new ListRepository(program6, "log6.txt");
                Controller ctrl6 = new Controller(repo6);
                menu.addCommand(new RunExampleCommand("6", "example 6", ctrl6));
            } catch (Exception e) {
                menu.addCommand(new RunExampleCommand("6", "Error example 6 " + e.getMessage(), null));
            }

            //Ref int v;new(v,20);print(rH(v)); wH(v,30);print(rH(v)+5);

            try{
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
                example7.typeCheck(new MyDict<>());
                ExecutionStack stack7 = new StackExecutionStack();
                SymbolTable symTable7 = new MapSymbolTable();
                Out out7 = new ListOut();
                FileTable fileTable7 = new MapFileTable();
                Heap heap7 = new MapHeap();
                ProgramState program7 = new ProgramState(stack7, symTable7, out7, fileTable7, heap7, 1);
                stack7.push(example7);
                Repository repo7 = new ListRepository(program7, "log7.txt");
                Controller ctrl7 = new Controller(repo7);
                menu.addCommand(new RunExampleCommand("7", "example 7", ctrl7));
            }catch (Exception e){
                menu.addCommand(new RunExampleCommand("7", "Error example 7 " + e.getMessage(), null));
            }

            //Ref int v;new(v,20);Ref Ref int a; new(a,v); new(v,30);print(rH(rH(a)))
            try {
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
                example8.typeCheck(new MyDict<>());
                ExecutionStack stack8 = new StackExecutionStack();
                SymbolTable symTable8 = new MapSymbolTable();
                Out out8 = new ListOut();
                FileTable fileTable8 = new MapFileTable();
                Heap heap8 = new MapHeap();
                ProgramState program8 = new ProgramState(stack8, symTable8, out8, fileTable8, heap8, 1);
                stack8.push(example8);
                Repository repo8 = new ListRepository(program8, "log8.txt");
                Controller ctrl8 = new Controller(repo8);
                menu.addCommand(new RunExampleCommand("8", "example 8", ctrl8));
            }catch (Exception e) {
                menu.addCommand(new RunExampleCommand("8", "Error example 8 " + e.getMessage(), null));
            }

            //int v; v=4; (while (v>0) print(v);v=v-1);print(v)

            try{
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
                example9.typeCheck(new MyDict<>());
                ExecutionStack stack9 = new StackExecutionStack();
                SymbolTable symTable9 = new MapSymbolTable();
                Out out9 = new ListOut();
                FileTable fileTable9 = new MapFileTable();
                Heap heap9 = new MapHeap();
                ProgramState program9 = new ProgramState(stack9, symTable9, out9, fileTable9, heap9, 1);
                stack9.push(example9);
                Repository repo9 = new ListRepository(program9, "log9.txt");
                Controller ctrl9 = new Controller(repo9);
                menu.addCommand(new RunExampleCommand("9", "example 9", ctrl9));
            }catch (Exception e){
                menu.addCommand(new RunExampleCommand("9", "Error example 9 " + e.getMessage(), null));
            }

            //int v; Ref int a; v=10;new(a,22);
            //fork(wH(a,30);
            // v=32;
            // print(v);
            // print(rH(a)));
            //print(v);
            // print(rH(a))

            try{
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
                example10.typeCheck(new MyDict<>());
                ExecutionStack stack10 = new StackExecutionStack();
                SymbolTable symTable10 = new MapSymbolTable();
                Out out10 = new ListOut();
                FileTable fileTable10 = new MapFileTable();
                Heap heap10 = new MapHeap();
                ProgramState program10 = new ProgramState(stack10, symTable10, out10, fileTable10, heap10, 1);
                stack10.push(example10);
                Repository repo10 = new ListRepository(program10, "log10.txt");
                Controller ctrl10 = new Controller(repo10);
                menu.addCommand(new RunExampleCommand("10", "example 10", ctrl10));
            }catch (Exception e) {
                menu.addCommand(new RunExampleCommand("10", "Error example 10 " + e.getMessage(), null));
            }

            menu.addCommand(new ExitCommand("0", "Exit"));
            menu.show();
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

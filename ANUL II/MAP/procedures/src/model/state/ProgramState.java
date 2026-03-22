package model.state;

import model.adts.MyIStack;
import model.adts.MyStack;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.statement.Statement;
import model.value.ReferenceValue;
import model.value.Value;

import java.util.*;
import java.util.stream.Collectors;

public final class ProgramState {
    private final int id;
    private static int nextId = 2;
    private final ExecutionStack executionStack;
    public Stack<SymbolTable> symbolTableStack;
    private final Out out;
    private final FileTable fileTable;
    private final Heap heap;
    private final ProcedureTable procedureTable;
   // private final Statement originalProgram;

    public ProgramState(ExecutionStack executionStack, Stack<SymbolTable> symbolTable,
                        Out out, FileTable fileTable, Heap heap, int id, ProcedureTable procedureTable) {
        this.executionStack = executionStack;
        this.symbolTableStack = symbolTable;
        if(symbolTable.isEmpty()) {
            this.symbolTableStack.push(new MapSymbolTable());
        }
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = id;
        this.procedureTable = procedureTable;
    }

    public static ProgramState newInstance(
            ExecutionStack executionStack, Stack<SymbolTable> symbolTable,
            Out out, FileTable fileTable, Heap heap, ProcedureTable procedureTable
    ) {
        return new ProgramState(
                executionStack, symbolTable,
                out, fileTable, heap, generateNextId(), procedureTable);
    }

    private synchronized static int generateNextId() {
        return nextId++;
    }



    public ExecutionStack executionStack() {
        return executionStack;
    }

    public Stack<SymbolTable> getSymbolTableStack() {return symbolTableStack;}

    public SymbolTable symbolTable() {
        return symbolTableStack.peek();
    }

    public Out out() {
        return out;
    }

    public FileTable fileTable(){
        return fileTable;
    }

    public Heap heap() {
        return heap;
    }

    public ProcedureTable procedureTable(){return procedureTable;}

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ProgramState) obj;
        return Objects.equals(this.executionStack, that.executionStack) &&
                Objects.equals(this.symbolTableStack, that.symbolTableStack) &&
                Objects.equals(this.out, that.out) &&
                Objects.equals(this.fileTable, that.fileTable) &&
                Objects.equals(this.heap, that.heap) &&
                this.id == that.id &&
                Objects.equals(this.procedureTable, that.procedureTable);
    }

    public List<Integer> getReachableAddresses() throws ADTException {
        List<Integer> addresses = new ArrayList<>();
        Map<Integer, Value> heapTable = this.heap.getHeap();
        for (Object val : this.symbolTable().getContent().values()) {
            if (val instanceof ReferenceValue) {
                addresses.add(((ReferenceValue) val).getAddress());
            }
        }

        for (int i = 0; i < addresses.size(); i++) {
            Integer currentAddr = addresses.get(i);
            Value val = heapTable.get(currentAddr);
            if (val instanceof ReferenceValue) {
                Integer nextAddr = ((ReferenceValue) val).getAddress();
                if (!addresses.contains(nextAddr)) {
                    addresses.add(nextAddr);
                }
            }
        }
        return addresses;
    }

    @Override
    public int hashCode() {
        return Objects.hash(executionStack, symbolTableStack, out, fileTable, heap);
    }

    @Override
    public String toString() {
        return "----------------------ProgramState--------------------------------\n" +
                "ID: " + id + '\n' +
                "ExecutionStack: \n" + executionStack.toString() +
                "SymbolTable_" + id + ": \n" + symbolTableStack.toString() +
                "Out: \n" + out.toString() +
                "FileTable: \n" + fileTable.toString() + '\n'+
                "Heap: \n" + heap.toString() + '\n';
    }

    public ProgramState oneStepExec() throws MyException {
        if(executionStack.isEmpty())
            throw new MyException("ProgramState stack is empty");
        Statement crtStmt = executionStack.pop();
        return crtStmt.execute(this);
    }

    public boolean isNotCompleted(){
        return !executionStack.isEmpty();
    }

    public int getId() {
        return id;

    }

    public Stack<SymbolTable> cloneSymbolTableStack() {
        return symbolTableStack.stream()
                .map(SymbolTable::copy)
                .collect(Collectors.toCollection(Stack::new));
    }



}

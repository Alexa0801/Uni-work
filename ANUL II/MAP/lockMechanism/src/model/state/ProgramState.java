package model.state;

import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.statement.Statement;
import model.value.ReferenceValue;
import model.value.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class ProgramState {
    private final int id;
    private static int nextId = 2;
    private final ExecutionStack executionStack;
    private final SymbolTable symbolTable;
    private final Out out;
    private final FileTable fileTable;
    private final Heap heap;
    private final ILock lockTable;
   // private final Statement originalProgram;

    public ProgramState(ExecutionStack executionStack, SymbolTable symbolTable,
                        Out out, FileTable fileTable, Heap heap, ILock lockTable, int id) {
        this.executionStack = executionStack;
        this.symbolTable = symbolTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        this.lockTable = lockTable;
        this.id = id;
    }

    public static ProgramState newInstance(
            ExecutionStack executionStack, SymbolTable symbolTable,
            Out out, FileTable fileTable, Heap heap, ILock lockTable
    ) {
        return new ProgramState(
                executionStack, symbolTable,
                out, fileTable, heap, lockTable , generateNextId());
    }

    private synchronized static int generateNextId() {
        return nextId++;
    }



    public ExecutionStack executionStack() {
        return executionStack;
    }

    public SymbolTable symbolTable() {
        return symbolTable;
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

    public ILock lockTable() {
        return lockTable;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ProgramState) obj;
        return Objects.equals(this.executionStack, that.executionStack) &&
                Objects.equals(this.symbolTable, that.symbolTable) &&
                Objects.equals(this.out, that.out) &&
                Objects.equals(this.fileTable, that.fileTable) &&
                Objects.equals(this.heap, that.heap) &&
                Objects.equals(this.lockTable, that.lockTable) &&
                this.id == that.id;
    }

    public List<Integer> getReachableAddresses() throws ADTException {
        List<Integer> addresses = new ArrayList<>();
        Map<Integer, Value> heapTable = this.heap.getHeap();
        for (Object val : this.symbolTable.getContent().values()) {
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
        return Objects.hash(executionStack, symbolTable, out, fileTable, heap, lockTable, id);
    }

    @Override
    public String toString() {
        return "----------------------ProgramState--------------------------------\n" +
                "ID: " + id + '\n' +
                "ExecutionStack: \n" + executionStack.toString() +
                "SymbolTable_" + id + ": \n" + symbolTable.toString() +
                "Out: \n" + out.toString() +
                "FileTable: \n" + fileTable.toString() + '\n'+
                "Heap: \n" + heap.toString() + '\n' +
                "LockTable: \n" + lockTable.toString() + '\n';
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


}

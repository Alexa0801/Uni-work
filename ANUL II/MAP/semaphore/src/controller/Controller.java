package controller;

import model.adts.MyDict;
import model.adts.MyStack;
import model.exceptions.ADTException;
import model.exceptions.MyException;
import model.state.*;
import model.statement.Statement;
import model.value.Value;
import repository.Repository;

import java.io.IOException;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller {
    private final Repository repository;
    private boolean displayFlag = true;
    private ExecutorService executor;

    public Controller(Repository repository) {
        this.repository = repository;
    }

    public void setDisplayFlag(boolean value) {
        this.displayFlag = value;
    }

//    public ProgramState oneStep(ProgramState state) throws MyException {
//        ExecutionStack stack = state.executionStack();
//        Statement currentStatement = stack.pop();
//        return currentStatement.execute(state);
//    }

    public List<ProgramState> getPrograms() {
        return this.repository.getProgramList();
    }

    public void oneStepForAllPrg(List<ProgramState> programStateList) throws InterruptedException {
        List<Callable<ProgramState>> callList = programStateList.stream()
                .map((ProgramState p) -> (Callable<ProgramState>)() -> {return p.oneStepExec();})
                .collect(Collectors.toList());
        List<ProgramState> newPrgList = executor.invokeAll(callList).stream()
                .map(future -> {
                    try {
                        return future.get();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                        return null;
                    }
                })
                .filter(p -> p != null)
                .collect(Collectors.toList());
        programStateList.addAll(newPrgList);
        programStateList.forEach(prg -> {
            try {
                repository.logProgramState(prg);
                System.out.println(prg);
            } catch (IOException | MyException e) {
                throw new RuntimeException(e);
            }
        });
        repository.setProgramList(programStateList);
    }

    public void allSteps() throws InterruptedException {
        executor = Executors.newFixedThreadPool(2);
        List<ProgramState> programStateList = removeCompletedPrg(repository.getProgramList());
        while (programStateList.size() > 0) {
            programStateList.forEach(prg -> {
                Heap heap = prg.heap();
                try {
                    heap.setHeap(heap.safeGarbageCollector(prg.getReachableAddresses(), heap.getHeap()));
                } catch (ADTException e) {
                    throw new RuntimeException(e);
                }
            });
            oneStepForAllPrg(programStateList);
            programStateList = removeCompletedPrg(repository.getProgramList());
        }
        executor.shutdownNow();
        repository.setProgramList(programStateList);
    }


    public List<ProgramState> removeCompletedPrg(List<ProgramState> inputPrgList) {
        return inputPrgList.stream()
                .filter(p -> p.isNotCompleted())
                .collect(Collectors.toList());
    }

    public List<Statement> allExamples() {
        return repository.allExamples();
    }

    public void setProgram(Statement program) throws MyException {
        program.typeCheck(new MyDict<>());

        repository.clear();

        StackExecutionStack stack = new StackExecutionStack();
        stack.push(program);

        ProgramState prg = new ProgramState(
                stack,
                new MapSymbolTable(),
                new ListOut(),
                new MapFileTable(),
                new MapHeap(),
                1,
                new SemaphoreTable()
        );

        repository.addProgram(prg);
    }


    public void oneStep() throws InterruptedException {
        executor = Executors.newFixedThreadPool(2);
        List<ProgramState> prgList = removeCompletedPrg(repository.getProgramList());
        if (prgList.size() > 0) {
            prgList.forEach(prg -> {
                Heap heap = prg.heap();
                try {
                    heap.setHeap(heap.safeGarbageCollector(prg.getReachableAddresses(), heap.getHeap()));
                } catch (ADTException e) {
                    throw new RuntimeException(e);
                }
            });
            oneStepForAllPrg(prgList);
            prgList = removeCompletedPrg(repository.getProgramList());
        }
        executor.shutdownNow();
        repository.setProgramList(prgList);
    }

}

package model.state;

import model.exceptions.MyException;

import java.util.Map;

public interface ILock {
    int addNewLockTableEntry(int value);
    int getLockTableValue(int address) throws MyException;
    void updateLockTable(int address, int value) throws MyException;
    boolean isDefined(int address);
    void setContents(Map<Integer, Integer> newLockTable);
    Map<Integer, Integer> getContents();
    Map<Integer, Integer> getLockTable();
}

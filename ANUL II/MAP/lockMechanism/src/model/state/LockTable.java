package model.state;

import model.exceptions.MyException;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockTable implements ILock {

    private HashMap<Integer, Integer> lockTable;
    private int nextFreeAddress;
    private Lock mutex;

    public LockTable() {
        this.lockTable = new HashMap<>();
        this.nextFreeAddress = 1;
        this.mutex = new ReentrantLock();
    }

    @Override
    public int addNewLockTableEntry(int value) {
        mutex.lock();
        try {
            this.lockTable.put(nextFreeAddress, value);
            nextFreeAddress++;
            return nextFreeAddress - 1;
        } finally {
            mutex.unlock();
        }

    }

    @Override
    public int getLockTableValue(int address) throws MyException {
        mutex.lock();
        try {
            if (!lockTable.containsKey(address)) {
                throw new MyException("Address not found in lock table.");
            }
            return lockTable.get(address);
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public void updateLockTable(int address, int value) throws MyException {
        mutex.lock();
        try {
            if (!lockTable.containsKey(address)) {
                throw new MyException("Address not found in lock table.");
            }
            lockTable.put(address, value);
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public boolean isDefined(int address) {
        mutex.lock();
        try {
            return lockTable.containsKey(address);
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public void setContents(Map<Integer, Integer> newLockTable) {
        mutex.lock();
        try {
            this.lockTable.clear();
            this.lockTable.putAll(newLockTable);
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public Map<Integer, Integer> getContents() {
        mutex.lock();
        try {
            return this.lockTable;
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public Map<Integer, Integer> getLockTable() {
        mutex.lock();
        try {
            return this.lockTable;
        } finally {
            mutex.unlock();
        }
    }
}

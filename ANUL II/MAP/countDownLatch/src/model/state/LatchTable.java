package model.state;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LatchTable implements Latch{

    private Map<Integer, Integer> latchTable;
    private int nextFreeAddress;
    private Lock lock;

    public LatchTable() {
        this.latchTable = new HashMap<>();
        this.nextFreeAddress = 1;
        this.lock = new ReentrantLock();
    }

    @Override
    public int allocate(Integer value) {
        lock.lock();
        try{
            latchTable.put(nextFreeAddress, value);
            nextFreeAddress++;
            return nextFreeAddress - 1;
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public void put(Integer address, Integer value) {
        lock.lock();
        try{
            latchTable.put(address, value);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public void update(Integer address, Integer value) {
        lock.lock();
        try{
            latchTable.put(address, value);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public Integer get(Integer address) {
        lock.lock();
        try{
            return latchTable.get(address);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public boolean containsKey(Integer address) {
        lock.lock();
        try{
            return latchTable.containsKey(address);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public void remove(Integer address) {
        lock.lock();
        try{
            latchTable.remove(address);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public Map<Integer, Integer> getLatchTable() {
        lock.lock();
        try{
            return latchTable;
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        for (Integer key : this.latchTable.keySet()) {
            buffer.append(key).append("->").append(this.latchTable.get(key)).append("\n");
        }
        return buffer.toString();
    }


}

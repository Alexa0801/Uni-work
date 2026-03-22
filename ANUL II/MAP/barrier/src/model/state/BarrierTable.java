package model.state;

import javafx.util.Pair;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BarrierTable implements Barrier {

    private Map<Integer, Pair<Integer, List<Integer>>> barrierTable;
    private int nextFreeAddress;
    private Lock lock;

    public BarrierTable() {
        this.barrierTable = new HashMap<>();
        this.nextFreeAddress = 1;
        this.lock = new ReentrantLock();
    }

    @Override
    public Map<Integer, Pair<Integer, List<Integer>>> getBarrierTable() {
        lock.lock();
        try{
            return barrierTable;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int allocate(Pair<Integer, List<Integer>> value) {
        lock.lock();
        try{
            barrierTable.put(nextFreeAddress, value);
            nextFreeAddress++;
            return nextFreeAddress - 1;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void put(Integer address, Pair<Integer, List<Integer>> value) {
        lock.lock();
        try {
            barrierTable.put(address, value);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Pair<Integer, List<Integer>> get(Integer address) {
        lock.lock();
        try {
            return barrierTable.get(address);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public boolean containsKey(Integer address) {
        lock.lock();
        try {
            return barrierTable.containsKey(address);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void remove(Integer address) {
        lock.lock();
        try {
            barrierTable.remove(address);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        for (Integer key : this.barrierTable.keySet()) {
            buffer.append(key).append("->").append(this.barrierTable.get(key)).append("\n");
        }
        return buffer.toString();
    }

}


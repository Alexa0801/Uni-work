package model.state;

import javafx.util.Pair;
import java.lang.Integer;

import java.util.List;
import java.util.Map;

public interface Semaphore {
    int allocate(Pair<Integer, List<Integer>> value);
    void put(Integer address, Pair<Integer, List<Integer>> value);
    Pair<Integer, List<Integer>> get(Integer address);
    boolean containsKey(Integer address);
    void remove(Integer address);
    String toString();
    Map<Integer, Pair<Integer, List<Integer>>> getSemaphoreTable();
}

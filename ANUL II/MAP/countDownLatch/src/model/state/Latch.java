package model.state;

import javafx.util.Pair;

import java.util.List;
import java.util.Map;

public interface Latch {
    int allocate(Integer value);
    void put(Integer address, Integer value);
    void update(Integer address, Integer value);
    Integer get(Integer address);
    boolean containsKey(Integer address);
    void remove(Integer address);
    String toString();
    Map<Integer, Integer> getLatchTable();
}

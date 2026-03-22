package model.state;

import model.value.Value;

import java.util.Collection;

public interface Out {
    void add(Object value);
    String toString();
    public Collection<? extends Value> getList();
}

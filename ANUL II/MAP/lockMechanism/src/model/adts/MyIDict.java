package model.adts;

import model.exceptions.ADTException;

public interface MyIDict<TKey, TVal> {
    boolean isDefined(TKey key);
    void update(TKey key, TVal value) throws ADTException;
    TVal lookup(TKey key) throws ADTException;
    void add(TKey key, TVal value);
    String toString();

    MyIDict<TKey,TVal> deepCopy();
}

package model.adts;

import model.exceptions.ADTException;
import model.exceptions.MyException;

import java.util.HashMap;
import java.util.Map;

public class MyDict<TKey, TVal> implements MyIDict<TKey, TVal>{
    private final Map<TKey, TVal> dict;
    public MyDict() {
        this.dict = new HashMap<>();
    }

    @Override
    public boolean isDefined(TKey tKey) {
        return dict.containsKey(tKey);
    }

    @Override
    public void update(TKey tKey, TVal value) throws ADTException {
        if(!dict.containsKey(tKey))
            throw new ADTException("Can't update undefined variable");
        dict.put(tKey, value);
    }

    @Override
    public TVal lookup(TKey tKey) throws ADTException {
        if(!dict.containsKey(tKey))
            throw new ADTException("Variable not defined");
        return dict.get(tKey);
    }

    @Override
    public void add(TKey tKey, TVal value) {
        dict.put(tKey, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<TKey, TVal> entry : dict.entrySet()) {
            sb.append("  ")
                    .append(entry.getKey())
                    .append(" -> ")
                    .append(entry.getValue())
                    .append("\n");
        }
        return sb.toString();
    }

    @Override
    public MyIDict<TKey, TVal> deepCopy() {
        MyDict<TKey, TVal> newDict = new MyDict<>();
        for (TKey key : dict.keySet()) {
            newDict.add(key, dict.get(key));
        }
        return newDict;
    }

    public String[] getKeys() {
        String[] keys = new String[dict.size()];
        int index = 0;
        for (TKey key : dict.keySet()) {
            keys[index++] = key.toString();
        }
        return keys;
    }

    public void putAll(MyDict<TKey, TVal> map) {
        for (TKey key : map.dict.keySet()) {
            this.dict.put(key, map.dict.get(key));
        }
    }


}
